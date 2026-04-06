package com.ca.agent.infrastructure.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "agent.ai")
public class AgentAiProperties {

    private final Models models = new Models();

    public Models getModels() {
        return models;
    }

    public static class Models {
        private String fast;
        private String quality;

        public String getFast() {
            return fast;
        }

        public void setFast(String fast) {
            this.fast = fast;
        }

        public String getQuality() {
            return quality;
        }

        public void setQuality(String quality) {
            this.quality = quality;
        }
    }
}
