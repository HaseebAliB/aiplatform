package com.ailearning.aiplatform.dto;

import lombok.*;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {

    private String requestId;

    private Instant timestamp;

    private T data;
}