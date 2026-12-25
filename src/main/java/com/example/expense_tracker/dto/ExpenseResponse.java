package com.example.expense_tracker.dto;

import com.example.expense_tracker.entity.Expense;

import java.math.BigDecimal;
import java.time.Instant;

public record ExpenseResponse(
        Long id,
        String description,
        BigDecimal amount,
        String category,
        Instant createdAt
)
{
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
