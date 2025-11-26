package com.example.myorganisation.expenseManagementSystem.repository;

import com.example.myorganisation.expenseManagementSystem.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense,Long> {
}
