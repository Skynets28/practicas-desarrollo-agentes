package com.ca.agent.infrastructure.ai;

import com.ca.agent.domain.model.AgentModelRequest;
import com.ca.agent.domain.ports.StreamingAgentModelClient;
import com.ca.agent.infrastructure.config.AgentAiProperties;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public class SpringAiModelClientStream implements StreamingAgentModelClient {

    private final ChatClient chatClient;
    private final AgentAiProperties agentAiProperties;


    public SpringAiModelClientStream (ChatClient chatClient, AgentAiProperties agentAiProperties){
        this.chatClient = chatClient;
        this.agentAiProperties = agentAiProperties;
    }

    @Override
    public Flux<String> stream(AgentModelRequest request) {
        String model = resolveModel(request.modelProfile());

        return chatClient
                .prompt()
                .options(OpenAiChatOptions.builder().model(model).build())
                .user(request.userMessage())
                .stream()
                .content();
    }

    private String resolveModel(String modelProfile) {
        return switch (modelProfile) {
            case "fast" -> agentAiProperties.getModels().getFast();
            case "quality" -> agentAiProperties.getModels().getQuality();
            default -> throw new IllegalArgumentException("Perfil de modelo no soportado: " + modelProfile);
        };
    }
}
