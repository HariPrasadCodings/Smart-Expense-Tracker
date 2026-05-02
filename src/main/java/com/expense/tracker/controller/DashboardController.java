package com.expense.tracker.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.expense.tracker.dto.CategoryWiseSummary;
import com.expense.tracker.dto.ExpenseSummary;
import com.expense.tracker.service.DashboardService;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final @NonNull DashboardService dashboardService;

    @GetMapping("/summary")
    public ResponseEntity<ExpenseSummary> getMonthlySummary(
            @RequestParam int month, @RequestParam int year) {
        return new ResponseEntity<>(dashboardService.getMonthlySummary(month, year), HttpStatus.OK);
    }

    @GetMapping("/category-wise")
    public ResponseEntity<List<CategoryWiseSummary>> getCategoryWiseSummary(
            @RequestParam int month, @RequestParam int year) {
        return new ResponseEntity<>(dashboardService.getCategoryWiseSummary(month, year), HttpStatus.OK);
    }
}
