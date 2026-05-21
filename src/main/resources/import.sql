-- Insertar Usuarios (La contraseña es '1234' encriptada con BCrypt)
INSERT INTO user (username, password, email, fullname, role) VALUES ('admin', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', 'admin@email.com', 'Administrador Principal', 'ADMIN');
INSERT INTO user (username, password, email, fullname, role) VALUES ('alumno', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', 'alumno@email.com', 'Alumno de Prueba', 'USER');

-- Insertar Categorías
INSERT INTO category (title) VALUES ('Estudios');
INSERT INTO category (title) VALUES ('Trabajo');

-- Insertar Tags
INSERT INTO tag (name) VALUES ('Urgente');
INSERT INTO tag (name) VALUES ('Backend');

-- Insertar Tareas (Incluyendo los 2 campos extra: deadline y priority)
INSERT INTO task (title, description, completed, created_at, deadline, priority, author_id, category_id) VALUES ('Completar Spring Boot', 'Montar la API REST', false, NOW(), '2026-05-10 23:59:59', 'ALTA', 2, 1);
INSERT INTO task (title, description, completed, created_at, deadline, priority, author_id, category_id) VALUES ('Revisar correos', 'Revisar bandeja de entrada', true, NOW(), '2026-05-15 23:59:59', 'MEDIA', 1, 2);

-- Relacionar Tareas con Tags (Tabla intermedia)
INSERT INTO task_tags (task_id, tag_id) VALUES (1, 1);
INSERT INTO task_tags (task_id, tag_id) VALUES (1, 2);