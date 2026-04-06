package com.ca.agent.infrastructure.ai;

import com.ca.agent.domain.model.AgentModelRequest;
import com.ca.agent.domain.ports.StreamingAgentModelClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
public class SpringAiModelClientStream implements StreamingAgentModelClient {

    private final ChatClient chatClient;

    public SpringAiModelClientStream (ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @Override
    public Flux<String> stream(AgentModelRequest request) {
        return chatClient
                .prompt()
                .user(request.userMessage())
                .stream()
                .content();
    }
}
