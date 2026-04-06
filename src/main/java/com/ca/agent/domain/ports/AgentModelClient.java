package com.ca.agent.domain.ports;

import com.ca.agent.domain.model.AgentModelRequest;
import com.ca.agent.domain.model.AgentModelResponse;

public interface AgentModelClient {
    AgentModelResponse generate(AgentModelRequest request);
}
