package com.example.myorganisation.expenseManagementSystem.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class ExpenseRequestDto {

    private Double amount;
    private String note;

    private Long userId;
    private Long categoryId;
}
