package com.sevval.kanban_app_backend.mapper;

import com.sevval.kanban_app_backend.model.dto.request.StageRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.StageResponseDTO;
import com.sevval.kanban_app_backend.model.entity.Stage;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface StageMapper {
    Stage toEntity(StageRequestDTO request);
    StageResponseDTO toResponseDTO(Stage stage);

}
