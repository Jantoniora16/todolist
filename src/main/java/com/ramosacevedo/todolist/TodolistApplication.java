package com.ramosacevedo.todolist;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.jdbc.core.JdbcTemplate;

@SpringBootApplication
public class TodolistApplication {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	public static void main(String[] args) {
		SpringApplication.run(TodolistApplication.class, args);
	}

	@PostConstruct
	public void inyectarTablaEnLaNube() {
		System.out.println("=========================================");
		System.out.println("🚀 EJECUTANDO PARCHE DE BASE DE DATOS...");
		try {
			jdbcTemplate.execute("CREATE TABLE IF NOT EXISTS task_tags (" +
					"task_id BIGINT NOT NULL, " +
					"tag_id BIGINT NOT NULL, " +
					"PRIMARY KEY (task_id, tag_id), " +
					"CONSTRAINT fk_task FOREIGN KEY (task_id) REFERENCES task(id) ON DELETE CASCADE, " +
					"CONSTRAINT fk_tag FOREIGN KEY (tag_id) REFERENCES tag(id) ON DELETE CASCADE" +
					");");
			System.out.println("✅ TABLA 'task_tags' LISTA Y PROTEGIDA");
		} catch (Exception e) {
			System.out.println("⚠️ NOTA: " + e.getMessage());
		}
		System.out.println("=========================================");
	}
}