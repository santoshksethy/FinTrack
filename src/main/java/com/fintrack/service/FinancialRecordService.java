package com.fintrack.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fintrack.dto.CreateRecordRequest;
import com.fintrack.dto.RecordResponse;
import com.fintrack.dto.UpdateRecordRequest;
import com.fintrack.entity.FinancialRecord;
import com.fintrack.entity.TransactionType;
import com.fintrack.entity.User;
import com.fintrack.repository.FinancialRecordRepository;
import com.fintrack.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FinancialRecordService {

    private final FinancialRecordRepository recordRepository;
    private final UserRepository userRepository;

    public String createRecord(CreateRecordRequest request, String email) {

        User user = userRepository.findByEmail(email);
             //   .orElseThrow(() -> new RuntimeException("User not found"));

        FinancialRecord record = FinancialRecord.builder()
                .amount(request.getAmount())
                .type(request.getType())
                .category(request.getCategory())
                .description(request.getDescription())
                .date(request.getDate())
                .user(user)
                .build();

        recordRepository.save(record);

        return "Record created successfully";
    }

    public List<RecordResponse> getAllRecords() {

        return recordRepository.findAll()
                .stream()
                .map(r -> RecordResponse.builder()
                        .id(r.getId())
                        .amount(r.getAmount())
                        .type(r.getType())
                        .category(r.getCategory())
                        .description(r.getDescription())
                        .date(r.getDate())
                        .userEmail(r.getUser().getEmail())
                        .build())
                .toList();
    }
    
    public String updateRecord(Long id, UpdateRecordRequest request) {

        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        if (request.getAmount() != null) record.setAmount(request.getAmount());
        if (request.getType() != null) record.setType(request.getType());
        if (request.getCategory() != null) record.setCategory(request.getCategory());
        if (request.getDescription() != null) record.setDescription(request.getDescription());
        if (request.getDate() != null) record.setDate(request.getDate());

        recordRepository.save(record);

        return "Record updated successfully";
    }
    
    public String deleteRecord(Long id) {

        FinancialRecord record = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        recordRepository.delete(record);

        return "Record deleted successfully";
    }
    
    public List<RecordResponse> filterRecords(
            TransactionType type,
            String category,
            LocalDate startDate,
            LocalDate endDate) {

        return recordRepository.filterRecords(type, category, startDate, endDate)
                .stream()
                .map(r -> RecordResponse.builder()
                        .id(r.getId())
                        .amount(r.getAmount())
                        .type(r.getType())
                        .category(r.getCategory())
                        .description(r.getDescription())
                        .date(r.getDate())
                        .userEmail(r.getUser().getEmail())
                        .build())
                .toList();
    }
    
    public Page<FinancialRecord> getAllRecords(Pageable pageable) {
        return recordRepository.findByDeletedFalse(pageable);
    }
    
    public Page<FinancialRecord> searchRecords(
            TransactionType type,
            String category,
            LocalDate startDate,
            LocalDate endDate,
            String keyword,
            Pageable pageable) {

        return recordRepository.searchRecords(type, category, startDate, endDate, keyword, pageable);
    }
    
    
}