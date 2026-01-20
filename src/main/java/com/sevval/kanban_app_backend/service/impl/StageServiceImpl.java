package com.sevval.kanban_app_backend.service.impl;

import com.sevval.kanban_app_backend.mapper.StageMapper;
import com.sevval.kanban_app_backend.model.dto.request.StageRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.StageResponseDTO;
import com.sevval.kanban_app_backend.model.entity.Board;
import com.sevval.kanban_app_backend.model.entity.Stage;
import com.sevval.kanban_app_backend.repository.BoardRepository;
import com.sevval.kanban_app_backend.repository.StageRepository;
import com.sevval.kanban_app_backend.service.StageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StageServiceImpl implements StageService {
    private final StageRepository stageRepository;
    private final BoardRepository boardRepository;
    private final StageMapper stageMapper;

    @Override
    @Transactional
    public StageResponseDTO createStage(Integer boardId, StageRequestDTO request){
        Board board = boardRepository.findById(boardId)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "board bulunamadı"));

        Stage stage = stageMapper.toEntity(request);
        stage.setBoard(board);

        int nextPosition = board.getStages() != null ? board.getStages().size() : 0;
        stage.setPosition(nextPosition);
        Stage saved = stageRepository.save(stage);
        return stageMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<StageResponseDTO> getStagesByBoard(Integer boardId){
        return stageRepository.findByBoardIdOrderByPositionAsc(boardId)
                .stream()
                .map(stageMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StageResponseDTO getStageById(Integer id){
        Stage stage = stageRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "stage bulunamadı"));
        return stageMapper.toResponseDTO(stage);
    }

    @Override
    @Transactional
    public StageResponseDTO updateStage(Integer id, StageRequestDTO request){
        Stage existing = stageRepository.findById(id)
                .orElseThrow(()-> new ResponseStatusException(HttpStatus.NOT_FOUND, "stage bulunamadı"));

        if (request.title() != null && !request.title().isBlank()){
            existing.setTitle(request.title());
        }
        if (request.position() != null){
            existing.setPosition(request.position());
        }

        return stageMapper.toResponseDTO(existing);
    }

    @Override
    public void deleteStage(Integer id){
        if (!stageRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "stage bulunamadı");
        }
        stageRepository.deleteById(id);
    }
}
