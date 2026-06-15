package com.ailearning.aiplatform.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "app")
@Getter
@Setter
public class AppProperties {

    private Providers providers =
            new Providers();

    private Cache cache =
            new Cache();

    @Getter
    @Setter
    public static class Providers {

        private Provider openai =
                new Provider();

        private Provider claude =
                new Provider();

        private Provider ollama =
                new Provider();
    }

    @Getter
    @Setter
    public static class Provider {

        private boolean enabled;
    }

    @Getter
    @Setter
    public static class Cache {

        private boolean enabled;
    }
}
