package com.example.SAEP.GestaoEstoque.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Entity
@Table(name = "tb_produtos")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Produto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false)
    private Categoria categoria;
    @Column(nullable = false)
    private Boolean ativo = true;

    @Column(nullable = false)
    private String nome;
    private String descricao;
    private String tensao;
    private String conectividade;
    private String armazenamento;
    private String dimensao;
    private String resolucao;
    @Column(name = "quant_estoque")
    private Long quantEstoque;

    @Column(name = "estoque_min")
    private Long estoqueMin;



}
