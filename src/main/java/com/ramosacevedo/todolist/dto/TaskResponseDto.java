package com.ramosacevedo.todolist.dto;

import com.ramosacevedo.todolist.model.Priority;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * JUSTIFICACIÓN DEL DTO:
 * Modela la respuesta de una tarea hacia el cliente (Frontend). Resuelve el
 * problema de la recursividad infinita (Circular Reference) al serializar
 * relaciones bidireccionales en JSON. En lugar de devolver objetos anidados
 * complejos, devuelve strings simples (ej. categoryName, authorUsername).
 */
@Data
public class TaskResponseDto {
    private Long id;
    private String title;
    private String description;
    private Boolean completed;
    private LocalDateTime createdAt;
    private LocalDateTime deadline;
    private Priority priority;

    // Datos aplanados para facilitar la vista en cliente
    private String authorUsername;
    private String categoryName;
    private List<String> tagNames;
}