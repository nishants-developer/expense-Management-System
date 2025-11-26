package com.example.myorganisation.expenseManagementSystem.service;

import com.example.myorganisation.expenseManagementSystem.dto.request.ExpenseRequestDto;
import com.example.myorganisation.expenseManagementSystem.dto.response.ExpenseResponseDto;
import com.example.myorganisation.expenseManagementSystem.model.Category;
import com.example.myorganisation.expenseManagementSystem.model.Expense;
import com.example.myorganisation.expenseManagementSystem.model.User;
import com.example.myorganisation.expenseManagementSystem.repository.CategoryRepository;
import com.example.myorganisation.expenseManagementSystem.repository.ExpenseRepository;
import com.example.myorganisation.expenseManagementSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExpenseServiceImpl implements ExpenseService {


    private final ExpenseRepository expenseRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    @Override
    public ExpenseResponseDto addExpense(ExpenseRequestDto expenseRequestDto) {
        User user = userRepository.findById(expenseRequestDto.getUserId()).orElse(null);
        if(user == null){
            return null;

        }
        Category category = categoryRepository.findById(expenseRequestDto.getCategoryId()).orElse(null);
            if(category == null){
                return null;
            }

        Expense expense = Expense.builder()
                .amount(expenseRequestDto.getAmount())
                .note(expenseRequestDto.getNote())
                .user(user)
                .category(category)
                .build();

        Expense saved = expenseRepository.save(expense);
        return toDto(saved);
    }

    @Override
    public ExpenseResponseDto getExpenseById(Long id) {
        Expense expense = expenseRepository.findById(id).orElse(null);

        return expense==null?null:toDto(expense);
    }

    @Override
    public ExpenseResponseDto updateExpense(Long id, ExpenseRequestDto expenseRequestDto) {
        Expense expense = expenseRepository.findById(id).orElse(null);
        if(expense==null){
            return null;
        }
        Category category = categoryRepository.findById(expenseRequestDto.getCategoryId()).orElse(null);
        if(category == null){
            return null;
        }


        Expense updated = expenseRepository.save(expense);
        return toDto(updated);
    }

    @Override
    public List<ExpenseResponseDto> getAllExpenses() {

        return expenseRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    public ExpenseResponseDto toDto(Expense expense){
        return ExpenseResponseDto.builder()
                .id(expense.getId())
                .amount(expense.getAmount())
                .note(expense.getNote())
                .userId(expense.getUser() != null? expense.getUser().getId():null)
                .categoryId(expense.getCategory() != null? expense.getUser().getId():null)
                .build();
    }
}
