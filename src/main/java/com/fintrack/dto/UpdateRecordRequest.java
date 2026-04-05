package com.fintrack.dto;

import java.time.LocalDate;

import com.fintrack.entity.TransactionType;

import lombok.Data;

@Data
public class UpdateRecordRequest {

    private Double amount;
    private TransactionType type;
    private String category;
    private String description;
    private LocalDate date;
}