package com.ailearning.aiplatform.repository;

import com.ailearning.aiplatform.entity.PromptExecution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PromptExecutionRepository
        extends JpaRepository<PromptExecution, Long> {
}