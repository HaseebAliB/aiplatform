package com.ailearning.aiplatform.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "search_execution")
@Getter
@Setter
@NoArgsConstructor
public class SearchExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String requestId;

    private String searchStrategy;

    private Integer topK;

    private Long durationMs;

    private LocalDateTime createdAt;
}
