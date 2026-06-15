package com.ailearning.aiplatform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "prompt_execution")
@Getter
@Setter
@NoArgsConstructor
public class PromptExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestId;

    @Column(columnDefinition = "TEXT")
    private String prompt;

    private String model;

    private Integer inputTokens;

    private Integer outputTokens;

    private Long latencyMs;

    private Double estimatedCost;

    private LocalDateTime createdAt;
}