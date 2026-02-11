package com.expenseagent.core;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class ExpenseAgent {

    @Autowired
    private ExpenseRepository expenseRepository;

    public Expense addExpense(LocalDate date, String category, BigDecimal amount, String description) {
        Expense e = new Expense(date, category, amount, description);
        return expenseRepository.save(e);
    }

    public List<Expense> listExpenses() {
        return expenseRepository.findAll();
    }

    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepository.findById(id);
    }

    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    public Map<String, Object> getStats() {
        List<Expense> all = expenseRepository.findAll();
        Map<String, Object> stats = new HashMap<>();
        stats.put("total_expenses", all.size());

        BigDecimal total = all.stream()
                .map(Expense::getAmount)
                .filter(Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        stats.put("total_amount", total);

        Map<String, BigDecimal> byCategory = all.stream()
                .filter(e -> e.getCategory() != null && e.getAmount() != null)
                .collect(Collectors.groupingBy(Expense::getCategory,
                        Collectors.reducing(BigDecimal.ZERO, Expense::getAmount, BigDecimal::add)));
        stats.put("by_category", byCategory);

        return stats;
    }
}
