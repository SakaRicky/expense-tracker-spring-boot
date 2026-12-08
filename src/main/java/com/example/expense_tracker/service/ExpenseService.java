package com.example.expense_tracker.service;

import com.example.expense_tracker.entity.Expense;
import com.example.expense_tracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {
    private final ExpenseRepository expenseRepository;
    private final ReportFormatter reportFormatter;

    public  ExpenseService(ExpenseRepository expenseRepository, ReportFormatter reportFormatter) {
        this.expenseRepository = expenseRepository;
        this.reportFormatter = reportFormatter;
    }

    public Expense createExpense(Expense expense) {
        return this.expenseRepository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return this.expenseRepository.findAll();
    }

    public Optional<Expense> getExpenseById(Long id) {
        return Optional.of(this.expenseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Expense not found with id: " + id)));
    }

    public BigDecimal calculateTotalAmount(List<Expense> expenses) {
        List<BigDecimal> amounts = expenses.stream().map(Expense::getAmount).toList();
        return expenses.stream().map(Expense::getAmount).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public String generateSummaryReport(){
        List<Expense> allExpenses = getAllExpenses();
        BigDecimal totalAmount = calculateTotalAmount(allExpenses);

        return this.reportFormatter.format(allExpenses, totalAmount);
    }
}
