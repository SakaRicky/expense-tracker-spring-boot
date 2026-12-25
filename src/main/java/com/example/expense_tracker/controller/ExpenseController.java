package com.example.expense_tracker.controller;

import com.example.expense_tracker.dto.CreateExpenseRequest;
import com.example.expense_tracker.dto.ExpenseResponse;
import com.example.expense_tracker.entity.Expense;
import com.example.expense_tracker.service.ExpenseService;
import jakarta.validation.Valid;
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
    public Expense createExpense(@Valid @RequestBody CreateExpenseRequest createExpenseRequest){

        Expense expenseToBeSaved = new Expense();
        expenseToBeSaved.setDescription(createExpenseRequest.description());
        expenseToBeSaved.setCategory(createExpenseRequest.category());
        expenseToBeSaved.setAmount(createExpenseRequest.amount());

        return expenseService.createExpense(expenseToBeSaved);
    }

    @GetMapping
    public List<ExpenseResponse> getExpenses(){
        List<Expense> expenses = expenseService.getAllExpenses();
        List<ExpenseResponse> expenseResponses = new java.util.ArrayList<>(List.of());

        for (Expense expense: expenses){
            expenseResponses.add(ExpenseResponse.fromExpense(expense));
        }
        return expenseResponses;
    }

    @GetMapping("/{id}")
    public ExpenseResponse getExpenseById(@PathVariable Long id){
        Expense expense = expenseService.getExpenseById(id);

        return ExpenseResponse.fromExpense(expense);
    }
}
