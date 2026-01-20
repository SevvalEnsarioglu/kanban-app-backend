package com.sevval.kanban_app_backend.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@EqualsAndHashCode(callSuper = true)
@Table(name="task")
public class Task extends BaseEntity{

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "stage_id", nullable = false)
    private Stage stage;

    @Column(name="title", nullable = false)
    private String title;

    @Column(name="description", nullable=true)
    private String description;

    @Column(precision = 19, scale = 10, name="position", nullable=true)
    private BigDecimal position;

    @Column(name="priority", nullable = false)
    private String priority;

    @Column(name="due_date", nullable = true)
    private Instant dueDate;
}
