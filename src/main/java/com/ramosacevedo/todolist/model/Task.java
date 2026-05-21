package com.ramosacevedo.todolist.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "task")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String description;

    private Boolean completed = false;

    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();

    // AMPLIACIÓN 1: Fecha límite
    private LocalDateTime deadline;

    // AMPLIACIÓN 2: Prioridad
    @Enumerated(EnumType.STRING)
    private Priority priority;

    // Relación N:1 con Usuario (Autor)
    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private User author;

    // Relación N:1 con Categoría
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // Relación N:M con Tags
    @ManyToMany
    @JoinTable(
            name = "task_tags",
            joinColumns = @JoinColumn(name = "task_id"),
            inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    private List<Tag> tags;
}