package com.example.expense_tracker.service;

import com.example.expense_tracker.entity.Expense;

import java.math.BigDecimal;
import java.util.List;

public interface ReportFormatter {
    String format(List<Expense> expenses, BigDecimal total);
}