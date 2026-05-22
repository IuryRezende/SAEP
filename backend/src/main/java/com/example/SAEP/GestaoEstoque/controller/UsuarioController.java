package com.example.SAEP.GestaoEstoque.controller;

import com.example.SAEP.GestaoEstoque.dto.user.AlterarSenhaDTO;
import com.example.SAEP.GestaoEstoque.dto.user.CreateUsuarioDTO;
import com.example.SAEP.GestaoEstoque.dto.user.GetUsuarioDTO;
import com.example.SAEP.GestaoEstoque.global.ResponseDTO;
import com.example.SAEP.GestaoEstoque.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@PreAuthorize("hasRole('ADMIN')")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public ResponseEntity<List<GetUsuarioDTO>> findAll() {
        return ResponseEntity.ok(usuarioService.findAll());
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> create(@RequestBody @Valid CreateUsuarioDTO dto) {
        return ResponseEntity.status(201).body(usuarioService.create(dto));
    }

    @PatchMapping("/{id}/senha")
    public ResponseEntity<ResponseDTO> alterarSenha(
            @PathVariable Long id,
            @RequestBody @Valid AlterarSenhaDTO dto
    ) {
        return ResponseEntity.ok(usuarioService.alterarSenha(id, dto));
    }

    @PatchMapping("/{id}/toggle-ativo")
    public ResponseEntity<ResponseDTO> toggleAtivo(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.toggleAtivo(id));
    }
}