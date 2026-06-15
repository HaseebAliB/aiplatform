package com.ailearning.aiplatform.repository;

import com.ailearning.aiplatform.entity.EmbeddingExecution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmbeddingExecutionRepository
        extends JpaRepository<EmbeddingExecution, Long> {
}