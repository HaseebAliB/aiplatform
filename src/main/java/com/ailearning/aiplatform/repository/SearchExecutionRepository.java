package com.ailearning.aiplatform.repository;

import com.ailearning.aiplatform.entity.SearchExecution;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SearchExecutionRepository
        extends JpaRepository<SearchExecution, Long> {
}
