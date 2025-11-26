package com.example.myorganisation.expenseManagementSystem.repository;

import com.example.myorganisation.expenseManagementSystem.model.User;
import org.springframework.data.jpa.repository.JpaRepository;



public interface UserRepository extends JpaRepository<User,Long> {

}
