package com.expense.tracker.model;

import java.time.LocalDate;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Document(collection = "expenses")
public class Expense {

    @Id
    private String id;
    private Double amount;
    private String category;
    private String description;
    private LocalDate date;
    private String paymentMethod;   // CASH, CREDIT_CARD, DEBIT_CARD, UPI
    private String userId;
}
