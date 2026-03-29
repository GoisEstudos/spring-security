package com.gois.springsecurity.dto.request;

import jakarta.validation.constraints.NotEmpty;

public record RegisterUserRequest(
        @NotEmpty(message = "Nome é Obrigatorio")
        String nome,
        @NotEmpty(message = "Nome é Obrigatorio")
        String email,
        @NotEmpty(message = "Nome é Obrigatorio")
        String password
) {
}
