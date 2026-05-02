package com.expense.tracker.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.expense.tracker.dto.ExpenseDTO;
import com.expense.tracker.exception.ResourceNotFoundException;
import com.expense.tracker.model.Expense;
import com.expense.tracker.repository.ExpenseRepository;
import com.expense.tracker.service.ExpenseService;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final @NonNull ExpenseRepository expenseRepository;

    @Override
    public ExpenseDTO createExpense(ExpenseDTO expenseDTO) {
        // JAVA 8: Builder pattern for entity construction
        Expense expense = mapToEntity(expenseDTO);
        Expense savedExpense = expenseRepository.save(expense);
        return mapToDTO(savedExpense);
    }

    @Override
    public List<ExpenseDTO> getAllExpenses(String category, LocalDate startDate,
                                           LocalDate endDate, Double minAmount, Double maxAmount) {

        List<Expense> allExpenses = expenseRepository.findAll();

        // JAVA 8: Predicate chain for dynamic filtering
        // Start with a Predicate that always returns true
        Predicate<Expense> filterPredicate = expense -> true;

        // JAVA 8: Optional to handle nullable parameters and chain predicates
        if (Optional.ofNullable(category).isPresent()) {
            filterPredicate = filterPredicate
                    .and(expense -> expense.getCategory().equalsIgnoreCase(category));
        }

        if (Optional.ofNullable(startDate).isPresent()) {
            filterPredicate = filterPredicate
                    .and(expense -> !expense.getDate().isBefore(startDate));
        }

        if (Optional.ofNullable(endDate).isPresent()) {
            filterPredicate = filterPredicate
                    .and(expense -> !expense.getDate().isAfter(endDate));
        }

        if (Optional.ofNullable(minAmount).isPresent()) {
            filterPredicate = filterPredicate
                    .and(expense -> expense.getAmount() >= minAmount);
        }

        if (Optional.ofNullable(maxAmount).isPresent()) {
            filterPredicate = filterPredicate
                    .and(expense -> expense.getAmount() <= maxAmount);
        }

        // JAVA 8: Stream API with filter, map, collect
        // JAVA 8: Method reference (this::mapToDTO)
        return allExpenses.stream()
                .filter(filterPredicate)
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseDTO getExpenseById(String id) {
        // JAVA 8: Optional with orElseThrow (lambda)
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));
        return mapToDTO(expense);
    }

    @Override
    public ExpenseDTO updateExpense(String id, ExpenseDTO expenseDTO) {
        // JAVA 8: Optional with orElseThrow
        Expense existingExpense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));

        // JAVA 8: Optional for conditional updates - only update non-null fields
        Optional.ofNullable(expenseDTO.getAmount()).ifPresent(existingExpense::setAmount);
        Optional.ofNullable(expenseDTO.getCategory()).ifPresent(existingExpense::setCategory);
        Optional.ofNullable(expenseDTO.getDescription()).ifPresent(existingExpense::setDescription);
        Optional.ofNullable(expenseDTO.getDate()).ifPresent(existingExpense::setDate);
        Optional.ofNullable(expenseDTO.getPaymentMethod()).ifPresent(existingExpense::setPaymentMethod);

        Expense updatedExpense = expenseRepository.save(existingExpense);
        return mapToDTO(updatedExpense);
    }

    @Override
    public void deleteExpense(String id) {
        Expense expense = expenseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Expense not found with id: " + id));
        expenseRepository.delete(expense);
    }

    // JAVA 8: Builder pattern for DTO mapping
    private ExpenseDTO mapToDTO(Expense expense) {
        return ExpenseDTO.builder()
                .id(expense.getId())
                .amount(expense.getAmount())
                .category(expense.getCategory())
                .description(expense.getDescription())
                .date(expense.getDate())
                .paymentMethod(expense.getPaymentMethod())
                .userId(expense.getUserId())
                .build();
    }

    private Expense mapToEntity(ExpenseDTO dto) {
        return Expense.builder()
                .amount(dto.getAmount())
                .category(dto.getCategory())
                .description(dto.getDescription())
                .date(dto.getDate())
                .paymentMethod(dto.getPaymentMethod())
                .userId(dto.getUserId())
                .build();
    }
}
