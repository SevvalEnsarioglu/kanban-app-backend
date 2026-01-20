package com.sevval.kanban_app_backend.repository;

import com.sevval.kanban_app_backend.model.entity.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Integer> {
    @Query("SELECT MAX(t.position) FROM Task t WHERE t.stage.id = :stageId")
    BigDecimal findMaxPositionByStageId(@Param("stageId") Integer stageId);

    List<Task> findByStageIdOrderByPositionAsc(Integer stageId);
}
