package com.ailearning.aiplatform.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;

@Component
@RequiredArgsConstructor
@Slf4j
public class InfrastructureHealthRunner implements ApplicationRunner {

    private final DataSource dataSource;

    @Override
    public void run(ApplicationArguments args) {

        validateDatabase();

        log.info("Infrastructure validation completed");
    }

    private void validateDatabase() {

        try (Connection connection = dataSource.getConnection()) {

            boolean valid = connection.isValid(3);

            log.info("PostgreSQL reachable={}", valid);

        } catch (Exception e) {

            throw new RuntimeException(
                    "PostgreSQL validation failed",
                    e
            );
        }
    }
}
