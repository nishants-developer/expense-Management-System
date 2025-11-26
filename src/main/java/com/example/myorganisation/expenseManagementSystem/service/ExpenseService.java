package com.example.myorganisation.expenseManagementSystem.service;

import com.example.myorganisation.expenseManagementSystem.dto.request.ExpenseRequestDto;
import com.example.myorganisation.expenseManagementSystem.dto.response.ExpenseResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface ExpenseService {
    ExpenseResponseDto addExpense(ExpenseRequestDto expenseRequestDto);
    ExpenseResponseDto getExpenseById(Long id);
    ExpenseResponseDto updateExpense(Long id,ExpenseRequestDto expenseRequestDto);
    List<ExpenseResponseDto> getAllExpenses();
    void deleteExpense(Long id);
}
