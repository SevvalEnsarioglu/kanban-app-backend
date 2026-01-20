package com.sevval.kanban_app_backend.mapper;

import com.sevval.kanban_app_backend.model.dto.request.BoardRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.BoardResponseDTO;
import com.sevval.kanban_app_backend.model.entity.Board;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BoardMapper {
    Board toEntity(BoardRequestDTO request);
    BoardResponseDTO toResponseDTO(Board board);
}
