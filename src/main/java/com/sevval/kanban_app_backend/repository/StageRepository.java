package com.sevval.kanban_app_backend.repository;

import com.sevval.kanban_app_backend.model.entity.Stage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StageRepository extends JpaRepository<Stage, Integer> {
    List<Stage> findByBoardIdOrderByPositionAsc(Integer boardId);
}
