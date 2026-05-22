package com.example.SAEP.GestaoEstoque.repository;

import com.example.SAEP.GestaoEstoque.entity.Produto;
import com.example.SAEP.GestaoEstoque.entity.Usuario;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findAll(Sort sort);

    List<Produto> findAllByAtivoTrueOrderByNomeAsc();
}
