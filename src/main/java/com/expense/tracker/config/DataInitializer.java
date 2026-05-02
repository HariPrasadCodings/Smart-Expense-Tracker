package com.expense.tracker.config;

import java.time.LocalDate;
import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.expense.tracker.model.Category;
import com.expense.tracker.model.Expense;
import com.expense.tracker.repository.CategoryRepository;
import com.expense.tracker.repository.ExpenseRepository;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initData(CategoryRepository categoryRepository, ExpenseRepository expenseRepository) {
        return args -> {
            // Only seed if database is empty
            if (categoryRepository.count() == 0) {
                List<Category> categories = List.of(
                        Category.builder().name("Food").icon("fa-utensils").color("#FF5733").budgetLimit(5000.0).build(),
                        Category.builder().name("Transport").icon("fa-car").color("#33FF57").budgetLimit(3000.0).build(),
                        Category.builder().name("Shopping").icon("fa-shopping-bag").color("#3357FF").budgetLimit(4000.0).build(),
                        Category.builder().name("Entertainment").icon("fa-film").color("#FF33F5").budgetLimit(2000.0).build(),
                        Category.builder().name("Bills").icon("fa-file-invoice").color("#F5FF33").budgetLimit(8000.0).build(),
                        Category.builder().name("Health").icon("fa-heartbeat").color("#33FFF5").budgetLimit(3000.0).build()
                );
                categoryRepository.saveAll(categories);

                List<Expense> expenses = List.of(
                        Expense.builder().amount(250.0).category("Food").description("Groceries from BigBasket")
                                .date(LocalDate.now().minusDays(1)).paymentMethod("UPI").userId("user1").build(),
                        Expense.builder().amount(150.0).category("Transport").description("Uber ride to office")
                                .date(LocalDate.now().minusDays(2)).paymentMethod("UPI").userId("user1").build(),
                        Expense.builder().amount(2500.0).category("Shopping").description("Amazon order - headphones")
                                .date(LocalDate.now().minusDays(3)).paymentMethod("CREDIT_CARD").userId("user1").build(),
                        Expense.builder().amount(500.0).category("Entertainment").description("Movie tickets")
                                .date(LocalDate.now().minusDays(5)).paymentMethod("DEBIT_CARD").userId("user1").build(),
                        Expense.builder().amount(1200.0).category("Bills").description("Electricity bill")
                                .date(LocalDate.now().minusDays(7)).paymentMethod("UPI").userId("user1").build(),
                        Expense.builder().amount(800.0).category("Food").description("Restaurant dinner")
                                .date(LocalDate.now().minusDays(4)).paymentMethod("CASH").userId("user1").build(),
                        Expense.builder().amount(350.0).category("Health").description("Medicine from pharmacy")
                                .date(LocalDate.now().minusDays(6)).paymentMethod("UPI").userId("user1").build(),
                        Expense.builder().amount(1800.0).category("Shopping").description("Clothing from Myntra")
                                .date(LocalDate.now().minusDays(8)).paymentMethod("CREDIT_CARD").userId("user1").build(),
                        Expense.builder().amount(200.0).category("Transport").description("Metro card recharge")
                                .date(LocalDate.now().minusDays(10)).paymentMethod("UPI").userId("user1").build(),
                        Expense.builder().amount(600.0).category("Food").description("Weekly groceries")
                                .date(LocalDate.now().minusDays(12)).paymentMethod("DEBIT_CARD").userId("user1").build()
                );
                expenseRepository.saveAll(expenses);

                System.out.println("=== Sample data initialized with 6 categories and 10 expenses ===");
            }
        };
    }
}
