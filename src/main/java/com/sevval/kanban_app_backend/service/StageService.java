package com.sevval.kanban_app_backend.service;

import com.sevval.kanban_app_backend.model.dto.request.BoardRequestDTO;
import com.sevval.kanban_app_backend.model.dto.request.StageRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.StageResponseDTO;

import java.util.List;

public interface StageService {
    StageResponseDTO createStage(Integer boardId, StageRequestDTO request);

    StageResponseDTO getStageById(Integer id);

    StageResponseDTO updateStage(Integer id, StageRequestDTO request);

    void deleteStage(Integer id);

    List<StageResponseDTO> getStagesByBoard(Integer boardId);
}
