package com.expense.tracker.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExpenseSummary {

    private int month;
    private int year;
    private Double totalExpense;
    private Long totalTransactions;
    private Double averageExpense;
    private Double highestExpense;
    private Double lowestExpense;
    private List<CategoryWiseSummary> categoryBreakdown;
}
