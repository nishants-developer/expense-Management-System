package com.example.myorganisation.expenseManagementSystem.controller;

import com.example.myorganisation.expenseManagementSystem.dto.request.CategoryRequestDto;
import com.example.myorganisation.expenseManagementSystem.dto.response.CategoryResponseDto;
import com.example.myorganisation.expenseManagementSystem.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor
public class CategoryCategory {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryResponseDto> addCategory(@RequestBody CategoryRequestDto categoryRequestDto){
        CategoryResponseDto created = categoryService.addCategory(categoryRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> getCategoryById(@PathVariable Long id){
        CategoryResponseDto category = categoryService.getCategoryById(id);
        if(category == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not Found with id"+ id);
        }
        return ResponseEntity.ok(category);
    }

    @GetMapping
    public ResponseEntity<List<CategoryResponseDto>> gettAllCategories(){
        List<CategoryResponseDto> list = categoryService.gettAllCategories();
        return ResponseEntity.ok(list);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDto> updateCategory(@PathVariable Long id,@RequestBody CategoryRequestDto categoryRequestDto){
        CategoryResponseDto updated = categoryService.updateCategory(id,categoryRequestDto);
        if(updated == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Category not found with id"+id);
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id){
        categoryService.deleteCategory(id);
        return ResponseEntity.noContent().build();
    }
}
