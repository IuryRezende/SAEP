package com.example.SAEP.GestaoEstoque.dto.user;

import com.example.SAEP.GestaoEstoque.enums.PerfilUsuario;
import jakarta.validation.constraints.NotNull;

public record UpdateRoleDTO(
        @NotNull(message = "Role is mandatory")
        PerfilUsuario perfil){
}
