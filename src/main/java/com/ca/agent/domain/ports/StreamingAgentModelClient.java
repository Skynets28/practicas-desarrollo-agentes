package com.ca.agent.domain.ports;

import com.ca.agent.domain.model.AgentModelRequest;
import reactor.core.publisher.Flux;

public interface StreamingAgentModelClient {
    Flux<String> stream (AgentModelRequest request);
}
