package com.example.SAEP.GestaoEstoque.dto.user;


import com.example.SAEP.GestaoEstoque.entity.Usuario;

public record GetUsuarioDTO(
        Long id,
        String nome,
        String username,
        String email,
        String perfil,
        Boolean ativo      // ← adiciona
) {
    public GetUsuarioDTO(Usuario u) {
        this(u.getId(), u.getNome(), u.getUsername(), u.getEmail(), u.getPerfil().name(), u.getAtivo());
    }
}