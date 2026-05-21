package com.ramosacevedo.todolist.dto;

import com.ramosacevedo.todolist.model.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.List;

/**
 * JUSTIFICACIÓN DEL DTO:
 * Se utiliza para la creación y actualización de tareas. Permite desacoplar
 * los datos de entrada de la entidad JPA. Solo recibe IDs para las relaciones
 * (categoryId, tagIds) en lugar de objetos completos, facilitando el envío
 * desde el frontend. Incorpora validaciones de Jakarta para asegurar la integridad.
 */
@Data
public class TaskRequestDto {

    @NotBlank(message = "El título es obligatorio")
    private String title;

    private String description;

    private LocalDateTime deadline;

    @NotNull(message = "La prioridad es obligatoria")
    private Priority priority;

    private Long categoryId;

    private List<Long> tagIds;
}