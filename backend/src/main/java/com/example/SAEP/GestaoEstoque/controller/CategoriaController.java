package com.example.SAEP.GestaoEstoque.controller;

import com.example.SAEP.GestaoEstoque.dto.categoria.CriarCategoriaDTO;
import com.example.SAEP.GestaoEstoque.entity.Categoria;
import com.example.SAEP.GestaoEstoque.global.ResponseDTO;
import com.example.SAEP.GestaoEstoque.service.CategoriaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<Categoria>> findAll() {
        return ResponseEntity.ok(categoriaService.findAll());
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> create(@RequestBody @Valid CriarCategoriaDTO dto) {
        categoriaService.create(dto);
        return ResponseEntity.status(201).body(new ResponseDTO(true, "Categoria criada com sucesso"));
    }
}
