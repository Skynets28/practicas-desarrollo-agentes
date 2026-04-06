package com.ca.agent.api;

import com.ca.agent.api.dto.ChatRequest;
import com.ca.agent.api.dto.ChatResponse;
import com.ca.agent.application.AgentChatStreamUseCase;
import com.ca.agent.application.AgentChatUseCase;
import jakarta.validation.Valid;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/agent")
public class AgentChatController {
    private final AgentChatUseCase agentChatUseCase;
    private final AgentChatStreamUseCase agentChatStreamUseCase;

    public AgentChatController (AgentChatUseCase agentChatUseCase,
                                AgentChatStreamUseCase agentChatStreamUseCase){
        this.agentChatUseCase = agentChatUseCase;
        this.agentChatStreamUseCase = agentChatStreamUseCase;
    }

    @PostMapping("/chat")
    public ChatResponse ask (@RequestBody @Valid ChatRequest userMessage){
        String content = agentChatUseCase.execute(userMessage.message(), userMessage.modelProfile());
        return new ChatResponse(content);
    }

    @PostMapping(value = "/chat/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> askStream (@RequestBody @Valid ChatRequest userMessage){
        return agentChatStreamUseCase.execute(userMessage.message(), userMessage.modelProfile());
    }
}
