package com.sevval.kanban_app_backend.model.dto.request;

public record TaskMoveRequestDTO(
        Integer stageId,
        Integer prevTaskId,
        Integer nextTaskId
) {
}
