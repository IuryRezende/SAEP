package com.example.SAEP.GestaoEstoque.global;

import java.time.Instant;
import java.util.Map;

public record ResponseDTO(
        boolean success,
        String message,
        Map<String, String> errors,

        Instant loggedAt
){
    public ResponseDTO(boolean success, String message){
        this(success, message, null, Instant.now());
    }

    public ResponseDTO(String message){
        this(false, message, null, Instant.now());
    }

    public ResponseDTO(String message, Map<String, String> errors){
        this(false, message, errors, Instant.now());
    }
}