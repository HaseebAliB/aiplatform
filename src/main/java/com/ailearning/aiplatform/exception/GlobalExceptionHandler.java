package com.ailearning.aiplatform.exception;

import com.ailearning.aiplatform.dto.ApiResponse;
import com.ailearning.aiplatform.dto.RequestContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<String>> handle(
            Exception ex) {

        log.error(
                "Unhandled exception requestId={}",
                RequestContext.requestId(),
                ex
        );

        return ResponseEntity.internalServerError()
                .body(
                        ApiResponse.<String>builder()
                                .requestId(RequestContext.requestId())
                                .timestamp(Instant.now())
                                .data(ex.getMessage())
                                .build()
                );
    }
}
