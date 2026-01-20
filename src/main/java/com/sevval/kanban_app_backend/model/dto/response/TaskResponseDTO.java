package com.sevval.kanban_app_backend.model.dto.response;

import java.math.BigDecimal;
import java.time.Instant;

public record TaskResponseDTO(
        Integer id,
        String title,
        String description,
        String priority,
        BigDecimal position,
        Instant dueDate
) {
}
