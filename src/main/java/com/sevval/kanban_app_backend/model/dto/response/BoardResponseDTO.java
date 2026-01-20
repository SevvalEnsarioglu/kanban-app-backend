package com.sevval.kanban_app_backend.model.dto.response;

import java.util.List;

public record BoardResponseDTO(
        Integer id,
        String title,
        List<StageResponseDTO> stages
) {
}
