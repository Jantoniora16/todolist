package com.ramosacevedo.todolist.repository;

import com.ramosacevedo.todolist.model.Priority;
import com.ramosacevedo.todolist.model.Task;
import com.ramosacevedo.todolist.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Búsquedas generales
    List<Task> findByAuthor(User author);
    List<Task> findByCompleted(Boolean completed);
    List<Task> findByTitleContainingIgnoreCase(String title);

    // Búsquedas por los campos de AMPLIACIÓN obligatorios
    List<Task> findByPriority(Priority priority);
    List<Task> findByDeadlineBefore(LocalDateTime date);
}