package com.example.myorganisation.expenseManagementSystem.dto.request;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class CategoryRequestDto {
    private String name;
    private String description;
}
