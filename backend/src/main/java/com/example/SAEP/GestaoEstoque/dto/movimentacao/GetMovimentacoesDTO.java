package com.example.SAEP.GestaoEstoque.dto.movimentacao;

import com.example.SAEP.GestaoEstoque.enums.TipoMovimentacao;

import java.time.LocalDateTime;

public record GetMovimentacoesDTO(
        String responsavel,
        String produto,
        Long quantidade,
        String tipo,
        String horarioMovimentacao) {
}
