package com.expense.tracker.service.impl;

import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.expense.tracker.dto.CategoryWiseSummary;
import com.expense.tracker.dto.ExpenseSummary;
import com.expense.tracker.model.Category;
import com.expense.tracker.model.Expense;
import com.expense.tracker.repository.CategoryRepository;
import com.expense.tracker.repository.ExpenseRepository;
import com.expense.tracker.service.DashboardService;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final @NonNull ExpenseRepository expenseRepository;
    private final @NonNull CategoryRepository categoryRepository;

    @Override
    public ExpenseSummary getMonthlySummary(int month, int year) {
        List<Expense> allExpenses = expenseRepository.findAll();

        // JAVA 8: Stream filter with LocalDate methods
        List<Expense> monthlyExpenses = allExpenses.stream()
                .filter(expense -> expense.getDate().getMonthValue() == month)
                .filter(expense -> expense.getDate().getYear() == year)
                .collect(Collectors.toList());

        // JAVA 8: DoubleSummaryStatistics - single pass for count, sum, min, max, average
        DoubleSummaryStatistics stats = monthlyExpenses.stream()
                .mapToDouble(Expense::getAmount)
                .summaryStatistics();

        // JAVA 8: Collectors.groupingBy + Collectors.summingDouble
        List<CategoryWiseSummary> categoryBreakdown = getCategoryWiseSummary(month, year);

        // JAVA 8: Builder pattern
        return ExpenseSummary.builder()
                .month(month)
                .year(year)
                .totalExpense(stats.getSum())
                .totalTransactions((long) stats.getCount())
                .averageExpense(stats.getCount() > 0 ? stats.getAverage() : 0.0)
                .highestExpense(stats.getCount() > 0 ? stats.getMax() : 0.0)
                .lowestExpense(stats.getCount() > 0 ? stats.getMin() : 0.0)
                .categoryBreakdown(categoryBreakdown)
                .build();
    }

    @Override
    public List<CategoryWiseSummary> getCategoryWiseSummary(int month, int year) {
        List<Expense> allExpenses = expenseRepository.findAll();

        // JAVA 8: Stream filter for date range
        List<Expense> monthlyExpenses = allExpenses.stream()
                .filter(expense -> expense.getDate().getMonthValue() == month
                        && expense.getDate().getYear() == year)
                .collect(Collectors.toList());

        // JAVA 8: Calculate total for percentage computation
        Double totalMonthlySpend = monthlyExpenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        // JAVA 8: Collectors.groupingBy with Collectors.summingDouble
        Map<String, Double> categoryTotals = monthlyExpenses.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.summingDouble(Expense::getAmount)));

        // JAVA 8: Collectors.groupingBy with Collectors.counting()
        Map<String, Long> categoryCounts = monthlyExpenses.stream()
                .collect(Collectors.groupingBy(
                        Expense::getCategory,
                        Collectors.counting()));

        // JAVA 8: Collectors.toMap - build budget limit lookup map
        Map<String, Double> budgetLimits = categoryRepository.findAll()
                .stream()
                .collect(Collectors.toMap(
                        Category::getName,
                        cat -> cat.getBudgetLimit() != null ? cat.getBudgetLimit() : 0.0,
                        (existing, replacement) -> existing));

        // JAVA 8: Stream over Map.entrySet, map to DTO, sorted, collect
        return categoryTotals.entrySet().stream()
                .map(entry -> {
                    String categoryName = entry.getKey();
                    Double totalAmount = entry.getValue();
                    Double budgetLimit = budgetLimits.getOrDefault(categoryName, 0.0);

                    return CategoryWiseSummary.builder()
                            .category(categoryName)
                            .totalAmount(totalAmount)
                            .transactionCount(categoryCounts.getOrDefault(categoryName, 0L))
                            .percentage(totalMonthlySpend > 0
                                    ? (totalAmount / totalMonthlySpend) * 100 : 0.0)
                            .budgetLimit(budgetLimit)
                            .overBudget(budgetLimit > 0 && totalAmount > budgetLimit)
                            .build();
                })
                .sorted(Comparator.comparing(CategoryWiseSummary::getTotalAmount).reversed())
                .collect(Collectors.toList());
    }
}
