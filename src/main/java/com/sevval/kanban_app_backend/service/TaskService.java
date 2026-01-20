package com.sevval.kanban_app_backend.service;

import com.sevval.kanban_app_backend.model.dto.request.TaskMoveRequestDTO;
import com.sevval.kanban_app_backend.model.dto.request.TaskRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.TaskResponseDTO;

import java.util.List;

public interface TaskService {
    TaskResponseDTO createTask(Integer stageId, TaskRequestDTO request);

    List<TaskResponseDTO> getTasksByStage(Integer stageId);

    TaskResponseDTO getTaskById(Integer id);

    TaskResponseDTO updateTask(Integer id, TaskRequestDTO request);

    TaskResponseDTO moveTask(Integer id, TaskMoveRequestDTO request);

    void deleteTask(Integer id);
}
