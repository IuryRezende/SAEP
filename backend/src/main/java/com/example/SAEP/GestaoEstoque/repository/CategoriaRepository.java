package com.example.SAEP.GestaoEstoque.repository;

import com.example.SAEP.GestaoEstoque.entity.Categoria;
import com.example.SAEP.GestaoEstoque.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long> {
}
