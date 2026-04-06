package com.ca.agent.api.dto;

import jakarta.validation.constraints.NotBlank;

public record ChatRequest (@NotBlank(message = "Hace falta la consulta") String message,
                           @NotBlank(message = "Hace falta el perfil de modelo") String modelProfile){
}
