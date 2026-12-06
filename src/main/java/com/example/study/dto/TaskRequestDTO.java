package com.example.study.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para receber dados da requisição (Request) com Bean Validation.
 */
public class TaskRequestDTO {

    @NotBlank(message = "O título não pode ser vazio ou nulo!")
    @Size(min = 3, max = 100, message = "O título deve ter entre 3 e 100 caracteres!")
    private String title;

    @Size(max = 500, message = "A descrição pode ter no máximo 500 caracteres!")
    private String description;

    // Getters e Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
