package com.fintrack.dto;

import java.time.LocalDate;

import com.fintrack.entity.TransactionType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RecordResponse {

    private Long id;
    private Double amount;
    private TransactionType type;
    private String category;
    private String description;
    private LocalDate date;
    private String userEmail;
}