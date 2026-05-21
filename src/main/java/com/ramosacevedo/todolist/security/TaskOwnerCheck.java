package com.ramosacevedo.todolist.security;

import com.ramosacevedo.todolist.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("ownerCheck")
public class TaskOwnerCheck {

    @Autowired
    private TaskRepository taskRepository;

    public boolean check(Long taskId, String username) {
        return taskRepository.findById(taskId)
                .map(task -> task.getAuthor().getUsername().equals(username))
                .orElse(false);
    }
}