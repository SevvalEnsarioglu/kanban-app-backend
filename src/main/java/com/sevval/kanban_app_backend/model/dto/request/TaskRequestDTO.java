package com.sevval.kanban_app_backend.model.dto.request;

import java.time.Instant;

public record TaskRequestDTO(
        String title,
        String description,
        String priority,
        Instant dueDate
) {
}
