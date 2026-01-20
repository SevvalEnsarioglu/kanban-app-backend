package com.sevval.kanban_app_backend.controller;

import com.sevval.kanban_app_backend.model.dto.request.BoardRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.BoardResponseDTO;
import com.sevval.kanban_app_backend.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {
    private final BoardService boardService;

    @PostMapping
    public ResponseEntity<BoardResponseDTO> createBoard(@RequestBody BoardRequestDTO request){
        BoardResponseDTO created = boardService.createBoard(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<BoardResponseDTO>> getAllBoards(){
        List<BoardResponseDTO> boardList = boardService.getAllBoards();
        return ResponseEntity.ok(boardList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BoardResponseDTO> getBoardById(@PathVariable Integer id){
        BoardResponseDTO board = boardService.getBoardById(id);
        return ResponseEntity.ok(board);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BoardResponseDTO> updateBoard(@PathVariable Integer id, @RequestBody BoardRequestDTO request){
        BoardResponseDTO updated = boardService.updateBoard(id,request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBoard(@PathVariable Integer id){
        boardService.deleteBoard(id);
        return ResponseEntity.noContent().build();
    }
}
