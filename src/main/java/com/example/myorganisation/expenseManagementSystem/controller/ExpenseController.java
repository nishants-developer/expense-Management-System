package com.example.myorganisation.expenseManagementSystem.controller;

import com.example.myorganisation.expenseManagementSystem.dto.request.ExpenseRequestDto;
import com.example.myorganisation.expenseManagementSystem.dto.response.ExpenseResponseDto;
import com.example.myorganisation.expenseManagementSystem.service.ExpenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
@RestController
@RequestMapping("api/v1/expenses")
@RequiredArgsConstructor
public class ExpenseController {
    private final ExpenseService expenseService;

    @PostMapping
    public ResponseEntity<ExpenseResponseDto> addExpense(@RequestBody ExpenseRequestDto expenseRequestDto){
        ExpenseResponseDto created = expenseService.addExpense(expenseRequestDto);

        if(created == null){
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"User not found");
        }
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("{/id}")
                .buildAndExpand(created.getId())
                .toUri();
        return ResponseEntity.created(location).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ExpenseResponseDto> getExpenseById(@PathVariable Long id){
        ExpenseResponseDto expense = expenseService.getExpenseById(id);
        if(expense == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.ok(expense);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ExpenseResponseDto> updateExpense(@PathVariable Long id,@RequestBody ExpenseRequestDto expenseRequestDto){
        ExpenseResponseDto updated = expenseService.updateExpense(id, expenseRequestDto);
        if(updated == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Expense Not found"+id);

        }
        return ResponseEntity.ok(updated);
    }

    @GetMapping
    public ResponseEntity<List<ExpenseResponseDto>> getAllExpenses(){
        List<ExpenseResponseDto> list = expenseService.getAllExpenses();
        return ResponseEntity.ok(list);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteExpense(@PathVariable Long id){
        expenseService.deleteExpense(id);
        return ResponseEntity.noContent().build();
    }
}
