package com.jsp.ExpenseTracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.jsp.ExpenseTracker.model.Expense;
import com.jsp.ExpenseTracker.service.ExpenseService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseService service;

    // Add Expense
    @PostMapping
    public Expense addExpense(@Valid @RequestBody Expense expense) {
        return service.save(expense);
    }

    // Get All Expenses
    @GetMapping
    public List<Expense> getAllExpenses() {
        return service.getAllExpenses();
    }

    // Get Expenses by Category
    @GetMapping("/category/{category}")
    public List<Expense> getExpensesByCategory(@PathVariable String category) {
        return service.getExpensesByCategory(category);
    }

    // Get Total Expense
    @GetMapping("/total")
    public double getTotalExpense() {
        return service.getTotalExpense();
    }

    // Get Total Expense by Category
    @GetMapping("/total/{category}")
    public double getTotalByCategory(@PathVariable String category) {
        return service.getTotalByCategory(category);
    }
    
    
    @GetMapping("/search")
    public List<Expense> searchExpenses(@RequestParam String keyword) {
        return service.searchExpenses(keyword);
    }
    
    @GetMapping("/monthly-summary")
    public double monthlySummary(@RequestParam int month) {
        return service.getMonthlySummary(month);
    }

    // Delete Expense
    @DeleteMapping("/{id}")
    public String deleteExpense(@PathVariable Long id) {
        boolean deleted = service.deleteExpense(id);

        if (deleted) {
            return "Expense deleted successfully.";
        } else {
            return "Expense not found.";
        }
    }
}