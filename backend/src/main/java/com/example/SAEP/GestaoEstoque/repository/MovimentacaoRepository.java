package com.example.SAEP.GestaoEstoque.repository;

import com.example.SAEP.GestaoEstoque.entity.Movimentacao;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MovimentacaoRepository extends JpaRepository<Movimentacao, Long> {
    boolean existsByUsuarioId(Long idUsuario);
}
