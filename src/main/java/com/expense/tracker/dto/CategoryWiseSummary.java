package com.expense.tracker.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryWiseSummary {

    private String category;
    private Double totalAmount;
    private Long transactionCount;
    private Double percentage;
    private Double budgetLimit;
    private Boolean overBudget;
}
