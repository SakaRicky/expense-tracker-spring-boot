package com.example.expense_tracker.dto;

import com.example.expense_tracker.entity.Expense;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.Instant;

public record ExpenseResponse(
        @NotNull Long id,
        @NotBlank String description,
        @NotNull @Positive BigDecimal amount,
        @NotBlank String category,
        @NotBlank Instant createdAt
)
{
    public static Expense toExpense(ExpenseResponse expenseResponse){
        if (expenseResponse == null){
            return null;
        }

        Expense expense = new Expense();
        expense.setAmount(expenseResponse.amount);
        expense.setCategory(expenseResponse.category);
        expense.setDescription(expenseResponse.description);

        return expense;
    }
    public static ExpenseResponse fromExpense(Expense expense){
        if (expense == null) {
            return null;
        }
        return new ExpenseResponse(
                expense.getId(),
                expense.getDescription(),
                expense.getAmount(),
                expense.getCategory(),
                expense.getCreatedAt()
        );
    }
}
