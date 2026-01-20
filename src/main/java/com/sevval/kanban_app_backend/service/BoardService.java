package com.sevval.kanban_app_backend.service;

import com.sevval.kanban_app_backend.model.dto.request.BoardRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.BoardResponseDTO;

import java.util.List;

public interface BoardService {
    BoardResponseDTO createBoard(BoardRequestDTO request);

    List<BoardResponseDTO> getAllBoards();

    BoardResponseDTO getBoardById(Integer id);

    BoardResponseDTO updateBoard(Integer id, BoardRequestDTO request);

    void deleteBoard(Integer id);
}
