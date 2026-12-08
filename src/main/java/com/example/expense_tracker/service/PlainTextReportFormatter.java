package com.example.expense_tracker.service;

import com.example.expense_tracker.entity.Expense;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class PlainTextReportFormatter implements ReportFormatter {
    @Override
    public String format(List<Expense> expenses, BigDecimal total) {
        return String.format("Total expense count %d, for a total amount %.2f.", expenses.size(), total);
    }
}