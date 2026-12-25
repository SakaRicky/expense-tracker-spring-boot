package com.example.expense_tracker.dto;

import com.example.expense_tracker.entity.Expense;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record CreateExpenseRequest(
        @NotBlank String description,
        @NotNull @Positive BigDecimal amount,
        @NotBlank String category
)
{
    public static Expense toExpense(CreateExpenseRequest createExpenseRequest){
        if (createExpenseRequest == null){
            return null;
        }

        Expense expense = new Expense();
        expense.setAmount(createExpenseRequest.amount);
        expense.setCategory(createExpenseRequest.category);
        expense.setDescription(createExpenseRequest.description);

        return expense;
    }
    public static CreateExpenseRequest fromExpense(Expense expense){
        if (expense == null) {
            return null;
        }
        return new CreateExpenseRequest(
                expense.getDescription(),
                expense.getAmount(),
                expense.getCategory()
        );
    }
}
