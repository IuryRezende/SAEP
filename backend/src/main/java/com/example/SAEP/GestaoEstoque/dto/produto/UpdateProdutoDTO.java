package com.example.SAEP.GestaoEstoque.dto.produto;

public record UpdateProdutoDTO(
        String nome,
        Long idCategoria,
        String descricao,
        String tensao,
        String conectividade,
        String armazenamento,
        String dimensao,
        String resolucao,
        Long quantEstoque,
        Long estoqueMin
) {}