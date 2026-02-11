package com.expenseagent;

import com.expenseagent.api.ExpenseController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ExpenseAgentApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ExpenseController expenseController;

    @Test
    void contextLoads() {
        // Verifies that the Spring context loads successfully
        assert expenseController != null;
    }

    @Test
    void testListExpenses() throws Exception {
        mockMvc.perform(get("/api/expenses"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }

    @Test
    void testAddExpense() throws Exception {
        String json = """
            {
                "date": "2024-02-01",
                "category": "Food",
                "amount": 25.50,
                "description": "Lunch"
            }
            """;

        mockMvc.perform(post("/api/expenses")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.category").value("Food"))
                .andExpect(jsonPath("$.amount").value(25.50));
    }

    @Test
    void testGetStats() throws Exception {
        mockMvc.perform(get("/api/expenses/stats"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.total_expenses").exists())
                .andExpect(jsonPath("$.total_amount").exists());
    }

    @Test
    void testGetExpenseNotFound() throws Exception {
        mockMvc.perform(get("/api/expenses/99999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Expense not found"));
    }
}
