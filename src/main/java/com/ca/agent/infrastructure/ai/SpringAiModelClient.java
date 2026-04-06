package com.ca.agent.infrastructure.ai;

import com.ca.agent.domain.model.AgentModelRequest;
import com.ca.agent.domain.model.AgentModelResponse;
import com.ca.agent.domain.ports.AgentModelClient;
import com.ca.agent.infrastructure.config.AgentAiProperties;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Component;

@Component
public class SpringAiModelClient implements AgentModelClient {

    private final ChatClient chatClient;
    private final AgentAiProperties agentAiProperties;

    public SpringAiModelClient (ChatClient chatClient, AgentAiProperties agentAiProperties){
        this.chatClient = chatClient;
        this.agentAiProperties = agentAiProperties;
    }

    @Override
    public AgentModelResponse generate(AgentModelRequest request) {
        String model = resolveModel(request.modelProfile());

        String content = chatClient
                .prompt()
                .options(OpenAiChatOptions.builder().model(model).build())
                .user(request.userMessage())
                .call()
                .content();
        return new AgentModelResponse(content);
    }

    private String resolveModel(String modelProfile) {
        return switch (modelProfile) {
            case "fast" -> agentAiProperties.getModels().getFast();
            case "quality" -> agentAiProperties.getModels().getQuality();
            default -> throw new IllegalArgumentException("Perfil de modelo no soportado: " + modelProfile);
        };
    }
}
