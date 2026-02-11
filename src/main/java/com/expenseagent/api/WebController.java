package com.expenseagent.api;

import com.expenseagent.core.Expense;
import com.expenseagent.core.ExpenseAgent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/")
public class WebController {

    @Autowired
    private ExpenseAgent expenseAgent;

    @GetMapping
    public String home(Model model) {
        List<Expense> expenses = expenseAgent.listExpenses();
        Map<String, Object> stats = expenseAgent.getStats();
        
        model.addAttribute("expenses", expenses);
        model.addAttribute("stats", stats);
        model.addAttribute("newExpense", new ExpenseForm());
        
        return "index";
    }

    @PostMapping("/add")
    public String addExpense(@ModelAttribute ExpenseForm form, RedirectAttributes redirectAttributes) {
        try {
            expenseAgent.addExpense(
                    form.getDate(),
                    form.getCategory(),
                    form.getAmount(),
                    form.getDescription()
            );
            redirectAttributes.addFlashAttribute("success", "Expense added successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to add expense: " + e.getMessage());
        }
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String deleteExpense(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            if (expenseAgent.getExpenseById(id).isPresent()) {
                expenseAgent.deleteExpense(id);
                redirectAttributes.addFlashAttribute("success", "Expense deleted successfully!");
            } else {
                redirectAttributes.addFlashAttribute("error", "Expense not found!");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to delete expense: " + e.getMessage());
        }
        return "redirect:/";
    }

    // Form backing object
    public static class ExpenseForm {
        private LocalDate date = LocalDate.now();
        private String category = "";
        private BigDecimal amount;
        private String description = "";

        public LocalDate getDate() { return date; }
        public void setDate(LocalDate date) { this.date = date; }
        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }
}
