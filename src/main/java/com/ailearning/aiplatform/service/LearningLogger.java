package com.ailearning.aiplatform.service;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public final class LearningLogger {

    private LearningLogger() {
    }

    public static void section(String title) {

        log.info("");
        log.info("=================================");
        log.info(title);
        log.info("=================================");
    }
}
