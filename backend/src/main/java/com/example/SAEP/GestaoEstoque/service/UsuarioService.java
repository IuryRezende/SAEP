package com.example.SAEP.GestaoEstoque.service;

import com.example.SAEP.GestaoEstoque.dto.user.AlterarSenhaDTO;
import com.example.SAEP.GestaoEstoque.dto.user.CreateUsuarioDTO;
import com.example.SAEP.GestaoEstoque.dto.user.GetUsuarioDTO;
import com.example.SAEP.GestaoEstoque.entity.Usuario;
import com.example.SAEP.GestaoEstoque.exceptions.user.BusinessException;
import com.example.SAEP.GestaoEstoque.exceptions.user.UserNotFoundException;
import com.example.SAEP.GestaoEstoque.global.ResponseDTO;
import com.example.SAEP.GestaoEstoque.repository.MovimentacaoRepository;
import com.example.SAEP.GestaoEstoque.repository.UsuarioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final MovimentacaoRepository movimentacaoRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, MovimentacaoRepository movimentacaoRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.movimentacaoRepository = movimentacaoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<GetUsuarioDTO> findAll() {
        return usuarioRepository.findAll(Sort.by(
                        Sort.Order.desc("ativo"),
                        Sort.Order.asc("nome")
                ))
                .stream()
                .map(GetUsuarioDTO::new)
                .toList();
    }

    public ResponseDTO create(CreateUsuarioDTO dto) {
        if (usuarioRepository.findByUsername(dto.username()).isPresent()) {
            throw new BusinessException("Username já cadastrado.");
        }
        Usuario usuario = new Usuario();
        usuario.setNome(dto.nome());
        usuario.setUsername(dto.username());
        usuario.setEmail(dto.email());
        usuario.setSenha(passwordEncoder.encode(dto.senha()));
        usuario.setPerfil(dto.perfil());
        usuarioRepository.save(usuario);
        return new ResponseDTO(true, "Usuário criado com sucesso");
    }

    public ResponseDTO alterarSenha(Long id, AlterarSenhaDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com id: " + id));
        usuario.setSenha(passwordEncoder.encode(dto.novaSenha()));
        usuarioRepository.save(usuario);
        return new ResponseDTO(true, "Senha alterada com sucesso");
    }

    public ResponseDTO toggleAtivo(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com id: " + id));
        usuario.setAtivo(!usuario.getAtivo());
        usuarioRepository.save(usuario);
        String msg = usuario.getAtivo() ? "Usuário ativado com sucesso" : "Usuário inativado com sucesso";
        return new ResponseDTO(true, msg);
    }
}