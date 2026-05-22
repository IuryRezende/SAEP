package com.example.SAEP.GestaoEstoque.controller;

import com.example.SAEP.GestaoEstoque.dto.movimentacao.CreateMovimentacaoDTO;
import com.example.SAEP.GestaoEstoque.dto.movimentacao.GetMovimentacoesDTO;
import com.example.SAEP.GestaoEstoque.global.ResponseDTO;
import com.example.SAEP.GestaoEstoque.service.MovimentacaoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movimentacoes")
public class MovimentacaoController {
    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    @GetMapping
    public ResponseEntity<List<GetMovimentacoesDTO>> findAll(){
        List<GetMovimentacoesDTO> response = movimentacaoService.findAllMovimentacoes();
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/{idUsuario}/responsavel/{idProduto}/produto")
    public ResponseEntity<ResponseDTO> registrar(
            @PathVariable Long idUsuario,
            @PathVariable Long idProduto,
            @RequestBody @Valid CreateMovimentacaoDTO dto
    ) {
        return ResponseEntity.status(201).body(movimentacaoService.registrar(idUsuario, idProduto, dto));
    }
}
