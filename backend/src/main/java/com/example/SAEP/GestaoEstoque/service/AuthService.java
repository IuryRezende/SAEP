package com.example.SAEP.GestaoEstoque.service;

import com.example.SAEP.GestaoEstoque.exceptions.user.UserNotFoundException;
import com.example.SAEP.GestaoEstoque.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String login){
        return usuarioRepository.findByUsernameOrEmail(login, login)
                .orElseThrow(UserNotFoundException::new);
    }


}
