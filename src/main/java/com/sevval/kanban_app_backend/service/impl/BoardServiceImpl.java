package com.sevval.kanban_app_backend.service.impl;

import com.sevval.kanban_app_backend.mapper.BoardMapper;
import com.sevval.kanban_app_backend.model.dto.request.BoardRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.BoardResponseDTO;
import com.sevval.kanban_app_backend.model.entity.Board;
import com.sevval.kanban_app_backend.repository.BoardRepository;
import com.sevval.kanban_app_backend.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {
    private final BoardRepository boardRepository;
    private final BoardMapper boardMapper;

    @Override
    @Transactional
    public BoardResponseDTO createBoard(BoardRequestDTO request){
        Board entity = boardMapper.toEntity(request);
        Board saved = boardRepository.save(entity);
        return boardMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BoardResponseDTO> getAllBoards(){
        return boardRepository.findAll(Sort.by("id"))
                .stream()
                .map(boardMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public BoardResponseDTO getBoardById(Integer id){
        Board board = boardRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "board bulunamadı"));
        return boardMapper.toResponseDTO(board);
    }

    @Override
    @Transactional
    public BoardResponseDTO updateBoard(Integer id, BoardRequestDTO request){
        Board existing = boardRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "board bulunamadı"));

        if (request.title() != null && !request.title().isBlank()){
           existing.setTitle(request.title());
        }
        Board updated = boardRepository.save(existing);
        return boardMapper.toResponseDTO(updated);
    }

    @Override
    @Transactional
    public void deleteBoard(Integer id){
        if (!boardRepository.existsById(id)){
           throw new ResponseStatusException(HttpStatus.NOT_FOUND, "board bulunamadı");
        }
        boardRepository.deleteById(id);
    }
}










