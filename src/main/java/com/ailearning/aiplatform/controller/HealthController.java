package com.ailearning.aiplatform.controller;

import com.ailearning.aiplatform.dto.ApiResponse;
import com.ailearning.aiplatform.dto.RequestContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;

@RestController
@RequestMapping("/health")
public class HealthController {

    @GetMapping
    public ApiResponse<?> health() {
        return ApiResponse.<String>builder()
                .requestId(RequestContext.requestId())
                .timestamp(Instant.now())
                .data("AI Platform Running")
                .build();
    }
}
