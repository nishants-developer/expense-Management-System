package com.example.myorganisation.expenseManagementSystem.dto.request;


import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class UserRequestDto {

    private String name;
    private String email;
    private String password;
}
