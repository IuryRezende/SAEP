package com.example.SAEP.GestaoEstoque.controller;

import com.example.SAEP.GestaoEstoque.dto.auth.LoginDTO;
import com.example.SAEP.GestaoEstoque.dto.auth.LoginResponseDTO;
import com.example.SAEP.GestaoEstoque.entity.Usuario;
import com.example.SAEP.GestaoEstoque.global.ResponseDTO;
import com.example.SAEP.GestaoEstoque.service.AuthService;
import com.example.SAEP.GestaoEstoque.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }


    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginDTO loginDTO){
        System.out.println("PAssou");
        System.out.println(loginDTO.login() + " " + loginDTO.password());
        var userAuth = new UsernamePasswordAuthenticationToken(
                loginDTO.login(),
                loginDTO.password()
        );
        Authentication auth = authenticationManager.authenticate(userAuth);

        Usuario usuario = (Usuario) auth.getPrincipal();

        String token = jwtService.generateToken(usuario.getUsername(), usuario.getPerfil().name());

        return ResponseEntity.ok().body(new LoginResponseDTO(
                true,
                "Login authorized",
                Map.of("id", usuario.getId().toString(),
                        "nome", usuario.getNome(),
                        "username", usuario.getUsername(),
                        "token", token,
                        "perfil", usuario.getPerfil().name())
        ));

    }

}