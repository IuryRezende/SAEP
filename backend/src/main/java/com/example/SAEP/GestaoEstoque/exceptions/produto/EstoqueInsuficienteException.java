package com.example.SAEP.GestaoEstoque.exceptions.produto;


public class EstoqueInsuficienteException extends RuntimeException {
    public EstoqueInsuficienteException() {
        super("Quantidade de saída excede o limite permitido pelo estoque mínimo");
    }
}