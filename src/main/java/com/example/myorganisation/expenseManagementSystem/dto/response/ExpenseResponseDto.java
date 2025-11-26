package com.example.myorganisation.expenseManagementSystem.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExpenseResponseDto {
    private Long id;
    private Double amount;
    private String note;


    private Long userId;
    private Long categoryId;
}
