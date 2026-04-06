package com.ca.agent.infrastructure.ai;

import com.ca.agent.domain.model.AgentModelRequest;
import com.ca.agent.domain.model.AgentModelResponse;
import com.ca.agent.domain.ports.AgentModelClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;

@Component
public class SpringAiModelClient implements AgentModelClient {

    private final ChatClient chatClient;

    public SpringAiModelClient (ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @Override
    public AgentModelResponse generate(AgentModelRequest request) {
        String content = chatClient
                .prompt()
                .user(request.userMessage())
                .call()
                .content();
        return new AgentModelResponse(content);
    }
}
