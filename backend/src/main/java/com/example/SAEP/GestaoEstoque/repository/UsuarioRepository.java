package com.example.SAEP.GestaoEstoque.repository;

import com.example.SAEP.GestaoEstoque.entity.Usuario;
import com.example.SAEP.GestaoEstoque.enums.PerfilUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);

    Optional<Usuario> findByUsernameOrEmail(String username, String email);

    Long countByPerfil(PerfilUsuario perfil);
}
