package com.expenseagent.api;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ExpenseRequest {
    private LocalDate date;
    private String category;
    private BigDecimal amount;
    private String description;

    public ExpenseRequest() {}

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
