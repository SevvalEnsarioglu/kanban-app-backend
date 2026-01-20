package com.sevval.kanban_app_backend.service.impl;

import com.sevval.kanban_app_backend.mapper.TaskMapper;
import com.sevval.kanban_app_backend.model.dto.request.TaskMoveRequestDTO;
import com.sevval.kanban_app_backend.model.dto.request.TaskRequestDTO;
import com.sevval.kanban_app_backend.model.dto.response.TaskResponseDTO;
import com.sevval.kanban_app_backend.model.entity.Stage;
import com.sevval.kanban_app_backend.model.entity.Task;
import com.sevval.kanban_app_backend.repository.StageRepository;
import com.sevval.kanban_app_backend.repository.TaskRepository;
import com.sevval.kanban_app_backend.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.math.MathContext;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final StageRepository stageRepository;
    private final TaskMapper taskMapper;

    private static final BigDecimal GAP_SIZE = BigDecimal.valueOf(10000);
    private static final BigDecimal MIN_POSITION = BigDecimal.valueOf(10000);

    @Override
    @Transactional
    public TaskResponseDTO createTask(Integer stageId, TaskRequestDTO request) {
        Stage stage = stageRepository.findById(stageId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Stage bulunamadı"));

        Task task = taskMapper.toEntity(request);
        task.setStage(stage);

        BigDecimal maxPos = taskRepository.findMaxPositionByStageId(stageId);
        if (maxPos == null) {
            task.setPosition(MIN_POSITION);
        } else {
            task.setPosition(maxPos.add(GAP_SIZE));
        }
        Task saved = taskRepository.save(task);
        return taskMapper.toResponseDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskResponseDTO> getTasksByStage(Integer stageId) {
        return taskRepository.findByStageIdOrderByPositionAsc(stageId)
                .stream()
                .map(taskMapper::toResponseDTO)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TaskResponseDTO getTaskById(Integer id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task bulunamadı"));
        return taskMapper.toResponseDTO(task);
    }

    @Override
    @Transactional
    public TaskResponseDTO updateTask(Integer id, TaskRequestDTO request) {
        Task existing = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task bulunamadı"));

        if (request.title() != null && !request.title().isBlank()) {
            existing.setTitle(request.title());
        }
        if (request.description() != null) {
            existing.setDescription(request.description());
        }
        if (request.priority() != null) {
            existing.setPriority(request.priority());
        }
        if (request.dueDate() != null) {
            existing.setDueDate(request.dueDate());
        }
        return taskMapper.toResponseDTO(existing);
    }

    @Override
    @Transactional
    public TaskResponseDTO moveTask(Integer id, TaskMoveRequestDTO request) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Task bulunamadı"));

        if (!task.getStage().getId().equals(request.stageId())) {
            Stage newStage = stageRepository.findById(request.stageId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Hedef Stage bulunamadı"));
            task.setStage(newStage);
        }

        BigDecimal newPosition = calculateNewPosition(request.prevTaskId(), request.nextTaskId());
        task.setPosition(newPosition);
        return taskMapper.toResponseDTO(task);
    }

    @Override
    public void deleteTask(Integer id) {
        if (!taskRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Task bulunamadı");
        }
        taskRepository.deleteById(id);
    }


    private BigDecimal calculateNewPosition(Integer prevTaskId, Integer nextTaskId) {
        BigDecimal prevPos = null;
        BigDecimal nextPos = null;

        if (prevTaskId != null) {
            prevPos = taskRepository.findById(prevTaskId)
                    .map(Task::getPosition)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Üstteki task (prev) veritabanında bulunamadı"));
        }

        if (nextTaskId != null) {
            nextPos = taskRepository.findById(nextTaskId)
                    .map(Task::getPosition)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Alttaki task (next) veritabanında bulunamadı"));
        }

        if (prevPos == null && nextPos != null) {
            return nextPos.divide(BigDecimal.valueOf(2), MathContext.DECIMAL128);
        }

        if (prevPos != null && nextPos == null) {
            return prevPos.add(GAP_SIZE);
        }

        if (prevPos != null && nextPos != null) {
            return prevPos.add(nextPos).divide(BigDecimal.valueOf(2), MathContext.DECIMAL128);
        }

        return MIN_POSITION;
    }
}