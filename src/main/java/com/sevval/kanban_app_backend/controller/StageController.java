package com.sevval.kanban_app_backend.controller;

import com.sevval.kanban_app_backend.model.dto.request.StageRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.StageResponseDTO;
import com.sevval.kanban_app_backend.service.BoardService;
import com.sevval.kanban_app_backend.service.StageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stages")
@RequiredArgsConstructor
public class StageController {
    private final StageService stageService;
    private final BoardService boardService;

    @PostMapping("/boards/{boardId}")
    public ResponseEntity<StageResponseDTO> createStage(@PathVariable Integer boardId, @RequestBody StageRequestDTO request){
        StageResponseDTO created = stageService.createStage(boardId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/boards/{boardId}")
    public ResponseEntity<List<StageResponseDTO>> getStagesByBoard(@PathVariable Integer boardId){
        List<StageResponseDTO> stageList = stageService.getStagesByBoard(boardId);
        return ResponseEntity.ok(stageList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StageResponseDTO> getStagesById(@PathVariable Integer id){
        StageResponseDTO stage = stageService.getStageById(id);
        return ResponseEntity.ok(stage);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StageResponseDTO> updateStage(@PathVariable Integer id, @RequestBody StageRequestDTO request){
        StageResponseDTO updated = stageService.updateStage(id, request);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStage(@PathVariable Integer id){
        stageService.deleteStage(id);
        return ResponseEntity.noContent().build();
    }
}
