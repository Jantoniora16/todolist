package com.ramosacevedo.todolist.controller;

import com.ramosacevedo.todolist.dto.UserSummaryDto;
import com.ramosacevedo.todolist.model.User;
import com.ramosacevedo.todolist.model.UserRole;
import com.ramosacevedo.todolist.repository.UserRepository;
import com.ramosacevedo.todolist.security.UserDetailsImpl;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@Tag(name = "1. Autenticación", description = "Endpoints públicos para registro y login")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Operation(summary = "Registrar nuevo usuario", description = "Crea una cuenta de usuario con rol USER por defecto.")
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            return ResponseEntity.badRequest().body("Error: El nombre de usuario ya existe.");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRole(UserRole.USER); // Por defecto todos son usuarios estándar
        userRepository.save(user);

        return ResponseEntity.status(HttpStatus.CREATED).body("Usuario registrado con éxito.");
    }

    @Operation(summary = "Obtener usuario autenticado", description = "Devuelve los datos del usuario que ha iniciado sesión.")
    @GetMapping("/me")
    public ResponseEntity<UserSummaryDto> getMe(@AuthenticationPrincipal UserDetailsImpl userDetails) {
        User user = userDetails.getUser();
        UserSummaryDto dto = new UserSummaryDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setFullname(user.getFullname());
        dto.setRole(user.getRole());
        return ResponseEntity.ok(dto);
    }
}