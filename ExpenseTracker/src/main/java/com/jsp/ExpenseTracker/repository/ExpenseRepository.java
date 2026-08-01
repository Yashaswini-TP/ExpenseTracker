
package com.jsp.ExpenseTracker.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.jsp.ExpenseTracker.model.Expense;

@Repository
public class ExpenseRepository {

    private List<Expense> expenses = new ArrayList<>();

    public Expense save(Expense expense) {
        expenses.add(expense);
        return expense;
    }

    public List<Expense> findAll() {
        return expenses;
    }
    
    public List<Expense> searchByTitle(String keyword) {
        return expenses.stream()
                .filter(e -> e.getTitle().toLowerCase()
                .contains(keyword.toLowerCase()))
                .collect(Collectors.toList());
    }
}