package com.example.SAEP.GestaoEstoque.dto.produto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateProdutoDTO(
        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotNull(message = "Categoria é obrigatória")
        Long categoriaId,

        String descricao,
        String tensao,
        String conectividade,
        String armazenamento,
        String dimensao,
        String resolucao,

        @NotNull(message = "Quantidade em estoque é obrigatória")
        Long quantidadeAtual,

        @NotNull(message = "Estoque mínimo é obrigatório")
        Long estoqueMinimo
) {}