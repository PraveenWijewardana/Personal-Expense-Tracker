package com.example.Personal_Expense_Tracker.repository;

import com.example.Personal_Expense_Tracker.entity.ExpenseEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ExpenseRepository extends JpaRepository<ExpenseEntity, UUID> {
    List<ExpenseEntity> findBydescription(String name);
}
