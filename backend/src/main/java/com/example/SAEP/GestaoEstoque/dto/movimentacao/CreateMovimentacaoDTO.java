package com.example.SAEP.GestaoEstoque.dto.movimentacao;

import com.example.SAEP.GestaoEstoque.enums.TipoMovimentacao;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record CreateMovimentacaoDTO(
        @NotNull(message = "Quantidade é obrigatória")
        @Positive(message = "Quantidade deve ser positiva")
        Long quantidade,

        @NotNull(message = "Tipo de movimentação é obrigatório")
        TipoMovimentacao tipoMovimentacao
) {}