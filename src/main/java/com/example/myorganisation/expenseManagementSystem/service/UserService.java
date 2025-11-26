package com.example.myorganisation.expenseManagementSystem.service;

import com.example.myorganisation.expenseManagementSystem.dto.request.UserRequestDto;
import com.example.myorganisation.expenseManagementSystem.dto.response.UserResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface UserService {
    UserResponseDto registerUser(UserRequestDto userRequestDto);
    UserResponseDto getUserById(Long id);
    List<UserResponseDto> getAllUser();
    UserResponseDto updateUser(Long id,UserRequestDto userRequestDto);
    void deleteUser(Long id);
}
