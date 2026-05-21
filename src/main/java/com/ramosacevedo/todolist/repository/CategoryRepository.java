package com.ramosacevedo.todolist.repository;

import com.ramosacevedo.todolist.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}