package com.sevval.kanban_app_backend.controller;

import com.sevval.kanban_app_backend.model.dto.request.TaskMoveRequestDTO;
import com.sevval.kanban_app_backend.model.dto.request.TaskRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.TaskResponseDTO;
import com.sevval.kanban_app_backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping("/stages/{stageId}")
    public ResponseEntity<TaskResponseDTO> createTask(@PathVariable Integer stageId, @RequestBody TaskRequestDTO request){
        TaskResponseDTO created = taskService.createTask(stageId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/stages/{stageId}")
    public ResponseEntity<List<TaskResponseDTO>> getTasksByStage(@PathVariable Integer stageId){
        List<TaskResponseDTO> tasklist = taskService.getTasksByStage(stageId);
        return ResponseEntity.ok(tasklist);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> getTaskById(@PathVariable Integer id){
        TaskResponseDTO task = taskService.getTaskById(id);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDTO> updateTask(@PathVariable Integer id, @RequestBody TaskRequestDTO request){
        TaskResponseDTO updated = taskService.updateTask(id, request);
        return ResponseEntity.ok(updated);
    }

    @PutMapping("/{id}/move")
    public ResponseEntity<TaskResponseDTO> moveTask(@PathVariable Integer id, @RequestBody TaskMoveRequestDTO request){
        TaskResponseDTO move = taskService.moveTask(id, request);
        return ResponseEntity.ok(move);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Integer id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
