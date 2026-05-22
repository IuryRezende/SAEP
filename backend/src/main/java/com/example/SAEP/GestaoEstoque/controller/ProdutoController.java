package com.example.SAEP.GestaoEstoque.controller;

import com.example.SAEP.GestaoEstoque.dto.movimentacao.MovimentacaoEstoqueDTO;
import com.example.SAEP.GestaoEstoque.dto.produto.CreateProdutoDTO;
import com.example.SAEP.GestaoEstoque.dto.produto.GetProdutoDTO;
import com.example.SAEP.GestaoEstoque.dto.produto.UpdateProdutoDTO;
import com.example.SAEP.GestaoEstoque.global.ResponseDTO;
import com.example.SAEP.GestaoEstoque.service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    public ResponseEntity<List<GetProdutoDTO>> findAll() {
        return ResponseEntity.ok(produtoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GetProdutoDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(produtoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> create(@RequestBody @Valid CreateProdutoDTO dto) {
        produtoService.create(dto);
        return ResponseEntity.status(201).body(new ResponseDTO(true, "Produto cadastrado com sucesso"));
    }

    @PatchMapping("/{id}/campos")
    public ResponseEntity<GetProdutoDTO> updateCampos(
            @PathVariable Long id,
            @RequestBody UpdateProdutoDTO dto
    ) {
        return ResponseEntity.ok(produtoService.updateCampos(id, dto));
    }

    @PatchMapping("/{id}/entrada")
    public ResponseEntity<GetProdutoDTO> entrada(
            @PathVariable Long id,
            @RequestBody @Valid MovimentacaoEstoqueDTO dto
    ) {
        return ResponseEntity.ok(produtoService.entrada(id, dto));
    }

    @PatchMapping("/{id}/saida")
    public ResponseEntity<GetProdutoDTO> saida(
            @PathVariable Long id,
            @RequestBody @Valid MovimentacaoEstoqueDTO dto
    ) {
        return ResponseEntity.ok(produtoService.saida(id, dto));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO> delete(@PathVariable Long id) {
        produtoService.delete(id);
        return ResponseEntity.ok(new ResponseDTO(true, "Produto deletado com sucesso"));
    }
}