package com.example.study.dto;

import com.example.study.helper.DateHelper;
import com.example.study.model.TaskEntity;

/**
 * DTO para retornar dados para o cliente (Response) incluindo o padrão fromEntity.
 */
public class TaskResponseDTO {

    private Long id;
    private String title;
    private String description;
    private String status;
    private String createdAtFormatted;

    /**
     * Padrão fromEntity: converte a entidade JPA em um DTO de resposta.
     */
    public static TaskResponseDTO fromEntity(TaskEntity entity) {
        if (entity == null) {
            return null;
        }
        TaskResponseDTO dto = new TaskResponseDTO();
        dto.id = entity.getId();
        dto.title = entity.getTitle();
        dto.description = entity.getDescription();
        dto.status = entity.isCompleted() ? "Concluído" : "Pendente";
        dto.createdAtFormatted = DateHelper.format(entity.getCreatedAt());
        return dto;
    }

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getStatus() { return status; }
    public String getCreatedAtFormatted() { return createdAtFormatted; }
}
