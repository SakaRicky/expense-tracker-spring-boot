package com.example.expense_tracker.controller;

import com.example.expense_tracker.dto.CreateExpenseRequest;
import com.example.expense_tracker.dto.ExpenseResponse;
import com.example.expense_tracker.entity.Expense;
import com.example.expense_tracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
    private final ExpenseService expenseService;


    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseResponse createExpense(@Valid @RequestBody CreateExpenseRequest createExpenseRequest){

        Expense expenseToBeSaved = CreateExpenseRequest.toExpense(createExpenseRequest);

        Expense savedExpense = expenseService.createExpense(expenseToBeSaved);

        return ExpenseResponse.fromExpense(savedExpense);
    }

    @GetMapping
    public List<ExpenseResponse> getExpenses(){
        return expenseService.getAllExpenses().stream()
                .map(ExpenseResponse::fromExpense)
                .toList();
    }

    @GetMapping("/{id}")
    public ExpenseResponse getExpenseById(@PathVariable Long id){
        Expense expense = expenseService.getExpenseById(id);

        return ExpenseResponse.fromExpense(expense);
    }
}
