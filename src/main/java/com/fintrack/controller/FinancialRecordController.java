package com.fintrack.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.fintrack.dto.CreateRecordRequest;
import com.fintrack.dto.RecordResponse;
import com.fintrack.dto.UpdateRecordRequest;
import com.fintrack.entity.FinancialRecord;
import com.fintrack.entity.TransactionType;
import com.fintrack.service.FinancialRecordService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/records")
@RequiredArgsConstructor
public class FinancialRecordController {

    private final FinancialRecordService recordService;

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public String createRecord(@RequestBody CreateRecordRequest request,
                               Authentication authentication) {

        String email = authentication.getName();

        return recordService.createRecord(request, email);
    }

    @PreAuthorize("hasAnyRole('ADMIN','ANALYST','VIEWER')")
    @GetMapping
    public List<RecordResponse> getAllRecords(@PageableDefault(size = 10, sort = "date") Pageable pageable)  {
        return recordService.getAllRecords();
    }
    
    
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public String updateRecord(@PathVariable Long id,
                               @RequestBody UpdateRecordRequest request) {
        return recordService.updateRecord(id, request);
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteRecord(@PathVariable Long id) {
        return recordService.deleteRecord(id);
    }
    
    @GetMapping("/filter")
    public List<RecordResponse> filterRecords(
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate) {

        return recordService.filterRecords(type, category, startDate, endDate);
    }
    
    @GetMapping("/search")
    public Page<FinancialRecord> searchRecords(
            @RequestParam(required = false) TransactionType type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate,
            @RequestParam(required = false) String keyword,
            Pageable pageable) {

        return recordService.searchRecords(type, category, startDate, endDate, keyword, pageable);
    }
}