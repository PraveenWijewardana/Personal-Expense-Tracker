package com.example.Personal_Expense_Tracker.service;

import com.example.Personal_Expense_Tracker.dto.ExpenseDto;
import com.example.Personal_Expense_Tracker.dto.ResponseDto;

import java.util.UUID;

public interface ExpenseService {
    ResponseDto addExpense(ExpenseDto expenseDto);

    ResponseDto getAllExpenses(int page);

    ResponseDto getExpenseById(UUID id);

    ResponseDto deleteExpense(UUID id);

    ResponseDto updateExpense(ExpenseDto expenseDto);

    ResponseDto exportExpensesToCsv();

    ResponseDto getTotalExpense();

    ResponseDto getTotalExpenseByCategory();

    ResponseDto getExpenseByName(String name);
}
