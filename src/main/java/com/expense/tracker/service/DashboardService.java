package com.expense.tracker.service;

import java.util.List;

import com.expense.tracker.dto.CategoryWiseSummary;
import com.expense.tracker.dto.ExpenseSummary;

public interface DashboardService {

    ExpenseSummary getMonthlySummary(int month, int year);

    List<CategoryWiseSummary> getCategoryWiseSummary(int month, int year);
}
