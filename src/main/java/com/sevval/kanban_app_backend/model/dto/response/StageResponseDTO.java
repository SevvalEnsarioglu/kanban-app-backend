package com.sevval.kanban_app_backend.model.dto.response;

import java.util.List;

public record StageResponseDTO(
        Integer id,
        String title,
        Integer position,
        List<TaskResponseDTO> tasks
) {
}
