package com.example.myorganisation.expenseManagementSystem.repository;

import com.example.myorganisation.expenseManagementSystem.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository <Category,Long> {
}
