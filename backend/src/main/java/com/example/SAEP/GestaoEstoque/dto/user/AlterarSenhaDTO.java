package com.example.SAEP.GestaoEstoque.dto.user;


import jakarta.validation.constraints.NotBlank;

public record AlterarSenhaDTO(
        @NotBlank(message = "Nova senha é obrigatória")
        String novaSenha
) {}