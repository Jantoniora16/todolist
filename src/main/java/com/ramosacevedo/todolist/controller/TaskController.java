package com.ramosacevedo.todolist.controller;

import com.ramosacevedo.todolist.dto.TaskRequestDto;
import com.ramosacevedo.todolist.dto.TaskResponseDto;
import com.ramosacevedo.todolist.model.Priority;
import com.ramosacevedo.todolist.model.Task;
import com.ramosacevedo.todolist.model.User;
import com.ramosacevedo.todolist.repository.CategoryRepository;
import com.ramosacevedo.todolist.repository.TaskRepository;
import com.ramosacevedo.todolist.repository.UserRepository;
import com.ramosacevedo.todolist.security.UserDetailsImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/task")
@Tag(name = "3. Tareas", description = "Gestión integral de tareas personales")
public class TaskController {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // Convertidor manual de Entidad a DTO (Puedes moverlo a un Service en el futuro)
    private TaskResponseDto convertToDto(Task task) {
        TaskResponseDto dto = new TaskResponseDto();
        dto.setId(task.getId());
        dto.setTitle(task.getTitle());
        dto.setDescription(task.getDescription());
        dto.setCompleted(task.getCompleted());
        dto.setCreatedAt(task.getCreatedAt());
        dto.setDeadline(task.getDeadline());
        dto.setPriority(task.getPriority());
        dto.setAuthorUsername(task.getAuthor().getUsername());
        if (task.getCategory() != null) {
            dto.setCategoryName(task.getCategory().getTitle());
        }
        return dto;
    }

    @Operation(summary = "Listar tareas del usuario", description = "Devuelve solo las tareas del usuario conectado.")
    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getMyTasks(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User me = userDetails.getUser();
        List<TaskResponseDto> tasks = taskRepository.findByAuthor(me)
                .stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.ok(tasks);
    }

    @Operation(summary = "Crear nueva tarea")
    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(
            @AuthenticationPrincipal UserDetailsImpl userDetails,
            @RequestBody TaskRequestDto request) {

        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setDeadline(request.getDeadline());
        task.setPriority(request.getPriority());
        task.setAuthor(userDetails.getUser());

        if (request.getCategoryId() != null) {
            task.setCategory(categoryRepository.findById(request.getCategoryId()).orElse(null));
        }

        Task savedTask = taskRepository.save(task);
        return ResponseEntity.ok(convertToDto(savedTask));
    }

    @Operation(summary = "Eliminar tarea", description = "Solo permite borrar si la tarea es tuya.")
    @PreAuthorize("@ownerCheck.check(#id, authentication.name)")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTask(@PathVariable Long id) {
        taskRepository.deleteById(id);
        return ResponseEntity.ok("Tarea eliminada correctamente");
    }

    // --- ENDPOINTS DE BÚSQUEDA EXIGIDOS ---

    @Operation(summary = "Buscar por Prioridad", description = "Busca tareas usando la ampliación de Prioridad (BAJA, MEDIA, ALTA)")
    @GetMapping("/search/priority")
    public ResponseEntity<List<TaskResponseDto>> searchByPriority(
            @Parameter(description = "Nivel de prioridad") @RequestParam Priority priority) {
        List<TaskResponseDto> tasks = taskRepository.findByPriority(priority)
                .stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.ok(tasks);
    }

    @Operation(summary = "Buscar por Fecha Límite", description = "Busca tareas que vencen antes de una fecha.")
    @GetMapping("/search/deadline")
    public ResponseEntity<List<TaskResponseDto>> searchByDeadline(
            @Parameter(description = "Fecha en formato ISO") @RequestParam String date) {
        LocalDateTime limit = LocalDateTime.parse(date);
        List<TaskResponseDto> tasks = taskRepository.findByDeadlineBefore(limit)
                .stream().map(this::convertToDto).collect(Collectors.toList());
        return ResponseEntity.ok(tasks);
    }
}