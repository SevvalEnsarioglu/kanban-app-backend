package com.sevval.kanban_app_backend.model.dto.request;

public record StageRequestDTO(
        String title,
        Integer position
) {
}
