package com.fintrack.dto;

import java.time.LocalDate;

import com.fintrack.entity.TransactionType;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateRecordRequest {

    @NotNull
    private Double amount;

    @NotNull
    private TransactionType type;

    @NotNull
    private String category;

    private String description;

    @NotNull
    private LocalDate date;
}