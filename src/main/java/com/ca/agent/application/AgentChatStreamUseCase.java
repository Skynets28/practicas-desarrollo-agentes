package com.ca.agent.application;

import com.ca.agent.domain.model.AgentModelRequest;
import com.ca.agent.domain.ports.StreamingAgentModelClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class AgentChatStreamUseCase {
    private final StreamingAgentModelClient streamingAgentModelClient;

    public AgentChatStreamUseCase (StreamingAgentModelClient streamingAgentModelClient){
        this.streamingAgentModelClient = streamingAgentModelClient;
    }

    public Flux<String> execute(String userMessage){
        AgentModelRequest request = new AgentModelRequest(userMessage);
        return streamingAgentModelClient.stream(request);
    }
}
