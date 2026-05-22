package com.example.SAEP.GestaoEstoque.dto.categoria;

import jakarta.validation.constraints.NotBlank;

public record CriarCategoriaDTO(
        @NotBlank(message = "Nome é obrigatório")
        String nome
) {}