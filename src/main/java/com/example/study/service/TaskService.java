package com.example.study.service;

import com.example.study.dto.TaskRequestDTO;
import com.example.study.dto.TaskResponseDTO;
import com.example.study.model.TaskEntity;
import com.example.study.repository.TaskRepository;
import com.example.study.specification.TaskSpecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * SERVICE
 * Contém a lógica de negócios da aplicação, conversões e chamadas ao repositório.
 */
@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    /**
     * Cria uma nova tarefa a partir do DTO de requisição.
     */
    public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {
        // Conversão DTO -> Entity (toEntity pattern)
        TaskEntity entity = new TaskEntity(requestDTO.getTitle(), requestDTO.getDescription());

        // Persistência no banco
        TaskEntity savedEntity = taskRepository.save(entity);

        // Conversão Entity -> DTO (fromEntity pattern) para retorno
        return TaskResponseDTO.fromEntity(savedEntity);
    }

    /**
     * Lista tarefas utilizando JPA Specification para filtros opcionais.
     */
    public List<TaskResponseDTO> listTasks(String titleLike, Boolean completed) {
        Specification<TaskEntity> spec = TaskSpecification.filterBy(titleLike, completed);
        List<TaskEntity> entities = taskRepository.findAll(spec);

        return entities.stream()
                .map(TaskResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    /**
     * Busca uma tarefa por ID ou lança exceção se não encontrada.
     */
    public TaskResponseDTO findById(Long id) {
        TaskEntity entity = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada com ID: " + id));
        return TaskResponseDTO.fromEntity(entity);
    }

    public TaskResponseDTO updateTask(TaskRequestDTO requestDTO) {
        TaskEntity entity = taskRepository.findByTitle(requestDTO.getTitle())
                .orElseThrow(() -> new RuntimeException("Tarefa não encontrada: " + requestDTO.getTitle()));
        entity.setDescription(requestDTO.getDescription());
        TaskEntity updatedEntity = taskRepository.save(entity);
        return TaskResponseDTO.fromEntity(updatedEntity);
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
}
