package com.example.Personal_Expense_Tracker.service.impl;

import com.example.Personal_Expense_Tracker.dto.ExpenseDto;
import com.example.Personal_Expense_Tracker.dto.ResponseDto;
import com.example.Personal_Expense_Tracker.entity.ExpenseEntity;
import com.example.Personal_Expense_Tracker.repository.ExpenseRepository;
import com.example.Personal_Expense_Tracker.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.io.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {

    private final ModelMapper modelMapper;
    private  final ExpenseRepository expenseRepository;

    @Override
    public ResponseDto addExpense(ExpenseDto expenseDto) {
        ExpenseEntity expenseEntity = modelMapper.map(expenseDto, ExpenseEntity.class);
        expenseEntity.setId(null);
        ExpenseEntity saved = expenseRepository.save(expenseEntity);
        return new ResponseDto<>(HttpStatus.CREATED, modelMapper.map(saved, ExpenseDto.class),"expense added success", LocalTime.now());
    }

    @Override
    public ResponseDto getAllExpenses(int page) {
        Pageable pageable = PageRequest.of(page, 10, Sort.by("amount").descending());
        Page<ExpenseEntity> expensePage = expenseRepository.findAll(pageable);

        List<ExpenseDto> expenseDtos = expensePage.getContent().stream()
                .map(e -> modelMapper.map(e, ExpenseDto.class))
                .toList();

        return new ResponseDto<>(HttpStatus.OK, expenseDtos, "Expenses retrieved successfully", LocalTime.now());
    }

    @Override
    public ResponseDto getExpenseById(UUID id) {
        ExpenseEntity expenseEntity = expenseRepository.findById(id).orElse(null);
        return new ResponseDto<>(expenseEntity == null ? HttpStatus.NO_CONTENT : HttpStatus.OK, modelMapper.map(expenseEntity, ExpenseDto.class), expenseEntity == null ? "Expense not found" : "Expense retrieved successfully", LocalTime.now());
    }

    @Override
    public ResponseDto deleteExpense(UUID id) {
        Integer count =0;
        expenseRepository.deleteById(id);
        return new ResponseDto<>(count == 0 ? HttpStatus.NO_CONTENT : HttpStatus.OK, null, count == 0 ? "Expense not found" : "Expense deleted successfully", LocalTime.now());
    }

    @Override
    public ResponseDto updateExpense(ExpenseDto expenseDto) {
        if (expenseDto.getId() == null) {
            return new ResponseDto<>(HttpStatus.BAD_REQUEST, null, "Expense id is required", LocalTime.now());
        }

        ExpenseEntity existing = expenseRepository.findById(expenseDto.getId()).orElse(null);
        if (existing == null) {
            return new ResponseDto<>(HttpStatus.NOT_FOUND, null, "Expense not found", LocalTime.now());
        }

        existing.setDescription(expenseDto.getDescription());
        existing.setAmount(expenseDto.getAmount());
        existing.setDate(expenseDto.getDate());
        existing.setCategory(expenseDto.getCategory());

        ExpenseEntity saved = expenseRepository.save(existing);
        return new ResponseDto<>(HttpStatus.OK, modelMapper.map(saved, ExpenseDto.class),
                "Expense updated successfully", LocalTime.now());
    }

    @Override
    public ResponseDto exportExpensesToCsv() {
        return null;
    }

    @Override
    public ResponseDto getTotalExpense() {
        List<ExpenseEntity> list = expenseRepository.findAll();
        Double totalExpense = list.stream().mapToDouble(ExpenseEntity::getAmount).sum();
        return new ResponseDto<>(HttpStatus.OK, totalExpense, "Total expense calculated successfully", LocalTime.now());
    }


    @Override
    public ResponseDto getTotalExpenseByCategory() {
        List<ExpenseEntity> list = expenseRepository.findAll();
        Map<String, Double> totalExpenseByCategory = list.stream()
                .collect(java.util.stream.Collectors.groupingBy(
                        expense -> expense.getCategory().name(),
                        java.util.stream.Collectors.summingDouble(ExpenseEntity::getAmount)
                ));
        return new ResponseDto<>(HttpStatus.OK, totalExpenseByCategory, "Total expense by category calculated successfully", LocalTime.now());
    }

    @Override
    public ResponseDto getExpenseByName(String name) {
        List<ExpenseEntity> expenseEntities = expenseRepository.findBydescription(name);
        if (expenseEntities.isEmpty()) {
            return new ResponseDto<>(HttpStatus.NO_CONTENT, null, "Expense not found", LocalTime.now());
        }
        List<ExpenseDto> expenseDtos = expenseEntities.stream()
                .map(expense -> modelMapper.map(expense, ExpenseDto.class))
                .collect(Collectors.toList());
        return new ResponseDto<>(HttpStatus.OK, expenseDtos, "Expense retrieved successfully", LocalTime.now());
    }

}
