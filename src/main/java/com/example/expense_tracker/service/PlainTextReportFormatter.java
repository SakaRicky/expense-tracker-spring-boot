package com.example.expense_tracker.service;

import com.example.expense_tracker.entity.Expense;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class PlainTextReportFormatter implements ReportFormatter {
    @Override
    public String format(List<Expense> expenses, BigDecimal total) {
        BigDecimal totalAmount = BigDecimal.ZERO;
        int expenseCount = 0;
        for(Expense e: expenses){
            totalAmount = totalAmount.add(e.getAmount());
            expenseCount += 1;
        }
        return String.format("Total expense count %s, for a total amount %f.", expenseCount, totalAmount.floatValue());
    }
}