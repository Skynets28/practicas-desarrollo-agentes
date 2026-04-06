package com.ca.agent.application;

import com.ca.agent.domain.model.AgentModelRequest;
import com.ca.agent.domain.model.AgentModelResponse;
import com.ca.agent.domain.ports.AgentModelClient;
import org.springframework.stereotype.Service;

@Service
public class AgentChatUseCase {
    private final AgentModelClient agentModelClient;

    public AgentChatUseCase(AgentModelClient agentModelClient){
        this.agentModelClient = agentModelClient;
    }

    public String execute(String userMessage, String modelProfile){
        AgentModelRequest request = new AgentModelRequest(userMessage, modelProfile);
        AgentModelResponse response = agentModelClient.generate(request);

        return response.content();
    }
}
