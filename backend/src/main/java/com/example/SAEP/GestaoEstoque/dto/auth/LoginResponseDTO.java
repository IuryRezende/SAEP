package com.example.SAEP.GestaoEstoque.dto.auth;

import java.util.Map;

public record LoginResponseDTO (
        boolean success,
        String message,
        Map<String, String> data ){
}
