package com.example.myorganisation.expenseManagementSystem.service;

import com.example.myorganisation.expenseManagementSystem.dto.request.CategoryRequestDto;
import com.example.myorganisation.expenseManagementSystem.dto.response.CategoryResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CategoryService {
    CategoryResponseDto addCategory(CategoryRequestDto categoryRequestDto);
    CategoryResponseDto getCategoryById(Long id);
    List<CategoryResponseDto> gettAllCategories();
    CategoryResponseDto updateCategory(Long id,CategoryRequestDto categoryRequestDto);
    void deleteCategory(Long id);
}
