package com.example.Personal_Expense_Tracker.controller;

import com.example.Personal_Expense_Tracker.dto.ExpenseDto;
import com.example.Personal_Expense_Tracker.dto.ResponseDto;
import com.example.Personal_Expense_Tracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/expenses")
@RequiredArgsConstructor
public class ExpensesController {

    private final ExpenseService expenseService;

    @PostMapping("/add")
    public ResponseDto addExpense(@RequestBody ExpenseDto expenseDto) {
        return expenseService.addExpense(expenseDto);
    }

    @GetMapping("/get-all")
    public ResponseDto getAllExpenses(@RequestParam(defaultValue = "0") int page){
        return expenseService.getAllExpenses(page);
    }

    @GetMapping("/get-by-id")
    public ResponseDto getExpenseById(@RequestParam UUID id) {
        return expenseService.getExpenseById(id);
    }

    @GetMapping("/get-by-name")
    public ResponseDto getExpenseByName(@RequestParam String name) {
        return expenseService.getExpenseByName(name);
    }

    @DeleteMapping("/delete-by-id")
    public ResponseDto deleteExpense(@RequestParam UUID id) {
        return expenseService.deleteExpense(id);
    }

    @GetMapping("/export/csv")
    public ResponseDto exportExpensesToCsv() {
        return expenseService.exportExpensesToCsv();
    }

    @GetMapping("/total-expense")
    public ResponseDto getTotalExpense() {
        return expenseService.getTotalExpense();
    }

    @GetMapping("/total-expense-by-category")
    public ResponseDto getTotalExpenseByCategory() {
        return expenseService.getTotalExpenseByCategory();
    }

    @PutMapping("update-by-id")
    public ResponseDto updateExpense(@RequestBody ExpenseDto expenseDto) {
        return expenseService.updateExpense(expenseDto);
    }
}
