package com.expense.tracker.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.expense.tracker.model.Expense;

public interface ExpenseRepository extends MongoRepository<Expense, String> {

    List<Expense> findByCategory(String category);

    List<Expense> findByDateBetween(LocalDate startDate, LocalDate endDate);

    List<Expense> findByCategoryAndDateBetween(String category, LocalDate startDate, LocalDate endDate);

    List<Expense> findByAmountBetween(Double minAmount, Double maxAmount);

    List<Expense> findByUserId(String userId);
}
