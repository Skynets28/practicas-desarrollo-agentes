package com.ca.agent.api.dto;

import jakarta.validation.constraints.NotBlank;
import org.springframework.messaging.handler.annotation.MessageMapping;

public record ChatRequest (@NotBlank(message = "Hace falta la consulta") String message){
}
