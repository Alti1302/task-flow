package com.example.study.controller;

import com.example.study.dto.TaskRequestDTO;
import com.example.study.dto.TaskResponseDTO;
import com.example.study.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLLER (Endpoints REST)
 * Expõe os endpoints HTTP para o consumo da API.
 */
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    /**
     * Endpoint POST /api/tasks
     * Cria uma nova tarefa com validações automáticas (@Valid).
     */
    @PostMapping
    public ResponseEntity<TaskResponseDTO> createTask(@Valid @RequestBody TaskRequestDTO requestDTO) {
        TaskResponseDTO responseDTO = taskService.createTask(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    /**
     * Endpoint GET /api/tasks
     * Lista tarefas com suporte a filtros opcionais (ex: ?titleLike=estudo&completed=false).
     */
    @GetMapping
    public ResponseEntity<List<TaskResponseDTO>> listTasks(
            @RequestParam(required = false) String titleLike,
            @RequestParam(required = false) Boolean completed) {
        List<TaskResponseDTO> tasks = taskService.listTasks(titleLike, completed);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Endpoint GET /api/tasks/{id}
     * Busca uma tarefa específica pelo ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> findById(@PathVariable Long id) {
        TaskResponseDTO task = taskService.findById(id);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Long id, @Valid @RequestBody TaskRequestDTO requestDTO) {
        requestDTO.setTitle(requestDTO.getTitle());
        TaskResponseDTO responseDTO = taskService.updateTask(requestDTO);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
