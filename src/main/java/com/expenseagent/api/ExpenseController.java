package com.expenseagent.api;

import com.expenseagent.core.Expense;
import com.expenseagent.core.ExpenseAgent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @Autowired
    private ExpenseAgent expenseAgent;

    @GetMapping
    public ResponseEntity<List<Expense>> listExpenses() {
        return ResponseEntity.ok(expenseAgent.listExpenses());
    }

    @PostMapping
    public ResponseEntity<Object> addExpense(@RequestBody ExpenseRequest request) {
        try {
            Expense e = expenseAgent.addExpense(
                    request.getDate(),
                    request.getCategory(),
                    request.getAmount(),
                    request.getDescription()
            );
            return ResponseEntity.status(HttpStatus.CREATED).body(e);
        } catch (Exception ex) {
            log.error("Error adding expense: {}", ex.getMessage(), ex);
            Map<String, String> error = new HashMap<>();
            error.put("error", "Failed to add expense");
            error.put("details", ex.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getExpense(@PathVariable Long id) {
        return expenseAgent.getExpenseById(id)
                .<ResponseEntity<Object>>map(ResponseEntity::ok)
                .orElseGet(() -> {
                    Map<String, String> error = new HashMap<>();
                    error.put("error", "Expense not found");
                    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteExpense(@PathVariable Long id) {
        if (expenseAgent.getExpenseById(id).isEmpty()) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Expense not found");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
        expenseAgent.deleteExpense(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Expense deleted successfully");
        return ResponseEntity.ok(response);
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        return ResponseEntity.ok(expenseAgent.getStats());
    }
}
