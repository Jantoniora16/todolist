package com.ramosacevedo.todolist.controller;

import com.ramosacevedo.todolist.dto.UserSummaryDto;
import com.ramosacevedo.todolist.model.Category;
import com.ramosacevedo.todolist.model.User;
import com.ramosacevedo.todolist.model.UserRole;
import com.ramosacevedo.todolist.repository.CategoryRepository;
import com.ramosacevedo.todolist.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@Tag(name = "2. Administración", description = "Endpoints para administradores y gestores")
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    // --- ENDPOINTS DE USUARIOS (Solo ADMIN) ---

    @Operation(summary = "Promocionar a Gestor", description = "Solo accesible por el Administrador.")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/users/{id}/promote")
    public ResponseEntity<?> promoteUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setRole(UserRole.GESTOR);
        userRepository.save(user);
        return ResponseEntity.ok("Usuario promocionado a GESTOR");
    }

    @Operation(summary = "Degradar a Usuario", description = "Solo accesible por el Administrador.")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/admin/users/{id}/demote")
    public ResponseEntity<?> demoteUser(@PathVariable Long id) {
        User user = userRepository.findById(id).orElseThrow();
        user.setRole(UserRole.USER);
        userRepository.save(user);
        return ResponseEntity.ok("Gestor degradado a USER");
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/users")
    public ResponseEntity<List<UserSummaryDto>> getAllUsers() {
        List<UserSummaryDto> users = userRepository.findAll().stream().map(user -> {
            UserSummaryDto dto = new UserSummaryDto();
            dto.setId(user.getId());
            dto.setUsername(user.getUsername());
            dto.setRole(user.getRole());
            return dto;
        }).collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    // --- ENDPOINTS DE CATEGORÍAS (ADMIN o GESTOR) ---

    @Operation(summary = "Crear Categoría", description = "Accesible por Admin o Gestor.")
    @PreAuthorize("hasAnyRole('ADMIN', 'GESTOR')")
    @PostMapping("/manager/categories")
    public ResponseEntity<Category> createCategory(@RequestBody Category category) {
        return ResponseEntity.ok(categoryRepository.save(category));
    }
}