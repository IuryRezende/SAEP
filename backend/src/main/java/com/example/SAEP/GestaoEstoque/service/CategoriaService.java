package com.example.SAEP.GestaoEstoque.service;

import com.example.SAEP.GestaoEstoque.dto.categoria.CriarCategoriaDTO;
import com.example.SAEP.GestaoEstoque.entity.Categoria;
import com.example.SAEP.GestaoEstoque.repository.CategoriaRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> findAll() {
        return categoriaRepository.findAll(Sort.by("nome").ascending());
    }

    public void create(CriarCategoriaDTO dto) {
        Categoria categoria = new Categoria();
        categoria.setNome(dto.nome());
        categoriaRepository.save(categoria);
    }
}