package com.example.SAEP.GestaoEstoque.dto.auth;

import jakarta.validation.constraints.NotBlank;

public record LoginDTO(
        @NotBlank String login,
        @NotBlank String password) {
}
