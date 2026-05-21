package com.ramosacevedo.todolist.dto;

import com.ramosacevedo.todolist.model.UserRole;
import lombok.Data;

/**
 * JUSTIFICACIÓN DEL DTO:
 * Este DTO se utiliza para devolver la información de un usuario al cliente
 * sin exponer datos sensibles. Evita que la contraseña (password) viaje en
 * las respuestas HTTP por motivos de seguridad.
 */
@Data
public class UserSummaryDto {
    private Long id;
    private String username;
    private String email;
    private String fullname;
    private UserRole role;
}