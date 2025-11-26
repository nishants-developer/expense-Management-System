package com.example.myorganisation.expenseManagementSystem.service;

import com.example.myorganisation.expenseManagementSystem.dto.request.CategoryRequestDto;
import com.example.myorganisation.expenseManagementSystem.dto.response.CategoryResponseDto;
import com.example.myorganisation.expenseManagementSystem.model.Category;
import com.example.myorganisation.expenseManagementSystem.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    @Override
    public CategoryResponseDto addCategory(CategoryRequestDto categoryRequestDto) {
        Category category = Category.builder()
                .name(categoryRequestDto.getName())
                .description(categoryRequestDto.getDescription())
                .build();

        Category saved = categoryRepository.save(category);
        return toDto(saved);
    }

    @Override
    public CategoryResponseDto getCategoryById(Long id) {
        Category category = categoryRepository.findById(id).orElse(null);

        return category == null? null : toDto(category);
    }

    @Override
    public List<CategoryResponseDto> gettAllCategories() {
        return categoryRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto categoryRequestDto) {

        Category updateCategory = categoryRepository.findById(id).orElse(null);
        if(updateCategory == null){
            return null;
        }
        updateCategory.setName(categoryRequestDto.getName());
        updateCategory.setDescription(categoryRequestDto.getDescription());
        Category updated = categoryRepository.save(updateCategory);
        return toDto(updated);
    }

    @Override
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);

    }
    private CategoryResponseDto toDto(Category category){
        return CategoryResponseDto.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }
}
