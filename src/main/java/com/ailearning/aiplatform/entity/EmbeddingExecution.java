package com.ailearning.aiplatform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "embedding_execution")
@Getter
@Setter
@NoArgsConstructor
public class EmbeddingExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestId;

    private String model;

    private Integer vectorDimension;

    private Long durationMs;

    private LocalDateTime createdAt;
}
