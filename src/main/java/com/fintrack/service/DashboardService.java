package com.fintrack.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.fintrack.dto.RecordResponse;
import com.fintrack.repository.FinancialRecordRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardService 
{
	 	private final FinancialRecordRepository recordRepository;
	 //   private final UserRepository userRepository;
	    
	    
	    public Map<String, Double> getSummary() {

	        Double income = recordRepository.getTotalIncome();
	        Double expense = recordRepository.getTotalExpense();

	        Map<String, Double> response = new HashMap<>();
	        response.put("totalIncome", income);
	        response.put("totalExpense", expense);
	        response.put("netBalance", income - expense);

	        return response;
	    }
	    
	    public List<Map<String, Object>> getCategorySummary() {

	        return recordRepository.getCategorySummary()
	                .stream()
	                .map(obj -> {
	                    Map<String, Object> map = new HashMap<>();
	                    map.put("category", obj[0]);
	                    map.put("total", obj[1]);
	                    return map;
	                })
	                .toList();
	    }
	    
	    public List<RecordResponse> getRecentTransactions() {

	        return recordRepository.findTop5ByOrderByDateDesc()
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
	    
	    public List<Map<String, Object>> getMonthlySummary() {

	        return recordRepository.getMonthlySummary()
	                .stream()
	                .map(obj -> {
	                    Map<String, Object> map = new HashMap<>();
	                    map.put("month", obj[0]);
	                    map.put("income", obj[1]);
	                    map.put("expense", obj[2]);
	                    return map;
	                })
	                .toList();
	    }

}
