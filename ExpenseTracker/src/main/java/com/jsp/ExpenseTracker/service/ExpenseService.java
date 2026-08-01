package com.jsp.ExpenseTracker.service;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.ExpenseTracker.model.Expense;
import com.jsp.ExpenseTracker.repository.ExpenseRepository;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository repo;

    public Expense save(Expense expense) {
        return repo.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return repo.findAll();
    }

    public List<Expense> getExpensesByCategory(String category) {
        return repo.findAll().stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public double getTotalExpense() {
        return repo.findAll().stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public double getTotalByCategory(String category) {
        return repo.findAll().stream()
                .filter(e -> e.getCategory().equalsIgnoreCase(category))
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    public boolean deleteExpense(Long id) {
        return repo.findAll().removeIf(e -> e.getId().equals(id));
    }
    public List<Expense> searchExpenses(String keyword) {
        return repo.searchByTitle(keyword);
    }
    
    public double getMonthlySummary(int month) {

        return repo.findAll().stream()
                .filter(e -> e.getDate().getMonthValue() == month)
                .mapToDouble(Expense::getAmount)
                .sum();
    }
}