package com.example.SAEP.GestaoEstoque.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

@Service
public class JwtService {

    private final Algorithm algorithm;

    public JwtService(@Value("pindamonhagaba") String secret){
        this.algorithm = Algorithm.HMAC256(secret);
    }

    public String generateToken(String username, String role){
        return JWT.create()
                .withSubject(username)
                .withClaim("role", role)
                .withIssuedAt(Instant.now())
                .withExpiresAt(Instant.now().plus(2, ChronoUnit.HOURS))
                .sign(algorithm);
    }

    public String extractSubject(String token){
        return JWT.require(algorithm)
                .build()
                .verify(token)
                .getSubject();
    }
    public boolean isTokenValid(String token){
        JWT.require(algorithm)
                .build()
                .verify(token);

        return true;
    }
}
