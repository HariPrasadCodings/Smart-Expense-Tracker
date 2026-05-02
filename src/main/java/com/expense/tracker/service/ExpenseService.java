package com.expense.tracker.service;

import java.time.LocalDate;
import java.util.List;

import com.expense.tracker.dto.ExpenseDTO;

public interface ExpenseService {

    ExpenseDTO createExpense(ExpenseDTO expenseDTO);

    List<ExpenseDTO> getAllExpenses(String category, LocalDate startDate, LocalDate endDate,
                                    Double minAmount, Double maxAmount);

    ExpenseDTO getExpenseById(String id);

    ExpenseDTO updateExpense(String id, ExpenseDTO expenseDTO);

    void deleteExpense(String id);
}
