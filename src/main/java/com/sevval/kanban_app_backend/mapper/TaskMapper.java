package com.sevval.kanban_app_backend.mapper;

import com.sevval.kanban_app_backend.model.dto.request.TaskRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.TaskResponseDTO;
import com.sevval.kanban_app_backend.model.entity.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    Task toEntity(TaskRequestDTO request);
    TaskResponseDTO toResponseDTO(Task task);
}
