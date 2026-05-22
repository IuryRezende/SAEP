package com.example.SAEP.GestaoEstoque.dto.produto;

import com.example.SAEP.GestaoEstoque.entity.Produto;

public record GetProdutoDTO(
        Long id,
        String nome,
        CategoriaDTO categoria,
        String descricao,
        String tensao,
        String conectividade,
        String armazenamento,
        String dimensao,
        String resolucao,
        Long quantidadeAtual,
        Long estoqueMinimo,
        Boolean ativo
) {
    public record CategoriaDTO(Long id, String nome) {}

    public GetProdutoDTO(Produto p) {
        this(
                p.getId(),
                p.getNome(),
                new CategoriaDTO(p.getCategoria().getId(), p.getCategoria().getNome()),
                p.getDescricao(),
                p.getTensao(),
                p.getConectividade(),
                p.getArmazenamento(),
                p.getDimensao(),
                p.getResolucao(),
                p.getQuantEstoque(),
                p.getEstoqueMin(),
                p.getAtivo()
        );
    }
}