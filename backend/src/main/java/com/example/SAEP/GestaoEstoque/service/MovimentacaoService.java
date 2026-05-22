package com.example.SAEP.GestaoEstoque.service;

import com.example.SAEP.GestaoEstoque.dto.movimentacao.CreateMovimentacaoDTO;
import com.example.SAEP.GestaoEstoque.dto.movimentacao.GetMovimentacoesDTO;
import com.example.SAEP.GestaoEstoque.entity.Movimentacao;
import com.example.SAEP.GestaoEstoque.entity.Produto;
import com.example.SAEP.GestaoEstoque.entity.Usuario;
import com.example.SAEP.GestaoEstoque.enums.TipoMovimentacao;
import com.example.SAEP.GestaoEstoque.exceptions.produto.EstoqueInsuficienteException;
import com.example.SAEP.GestaoEstoque.exceptions.produto.ProdutoNotFoundException;
import com.example.SAEP.GestaoEstoque.exceptions.user.UserNotFoundException;
import com.example.SAEP.GestaoEstoque.global.ResponseDTO;
import com.example.SAEP.GestaoEstoque.repository.MovimentacaoRepository;
import com.example.SAEP.GestaoEstoque.repository.ProdutoRepository;
import com.example.SAEP.GestaoEstoque.repository.UsuarioRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class MovimentacaoService {

    private final MovimentacaoRepository movimentacaoRepository;
    private final ProdutoRepository produtoRepository;
    private final UsuarioRepository usuarioRepository;

    public MovimentacaoService(MovimentacaoRepository movimentacaoRepository, ProdutoRepository produtoRepository, UsuarioRepository usuarioRepository) {
        this.movimentacaoRepository = movimentacaoRepository;
        this.produtoRepository = produtoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<GetMovimentacoesDTO> findAllMovimentacoes(){
        List<Movimentacao> movimentacoes = movimentacaoRepository.findAll(Sort.by("horarioMovimentacao").ascending());
        return movimentacoes.stream()
                .map(m -> new GetMovimentacoesDTO(
                        m.getUsuario().getUsername(),
                        m.getProduto().getNome(),
                        m.getQuantidade(),
                        m.getTipoMovimentacao().toString(),
                        m.getHorarioMovimentacao().toString()
                ))
                .toList();

    }

    public ResponseDTO registrar(Long idUsuario, Long idProduto, CreateMovimentacaoDTO dto) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new UserNotFoundException("Usuário não encontrado com id: " + idUsuario));

        Produto produto = produtoRepository.findById(idProduto)
                .orElseThrow(() -> new ProdutoNotFoundException(idProduto));

        if (dto.tipoMovimentacao() == TipoMovimentacao.SAIDA) {
            long disponivel = produto.getQuantEstoque() - produto.getEstoqueMin();
            if (dto.quantidade() > disponivel) {
                throw new EstoqueInsuficienteException();
            }
            produto.setQuantEstoque(produto.getQuantEstoque() - dto.quantidade());
        } else {
            produto.setQuantEstoque(produto.getQuantEstoque() + dto.quantidade());
        }

        produtoRepository.save(produto);

        Movimentacao movimentacao = new Movimentacao();
        movimentacao.setUsuario(usuario);
        movimentacao.setProduto(produto);
        movimentacao.setQuantidade(dto.quantidade());
        movimentacao.setTipoMovimentacao(dto.tipoMovimentacao());

        movimentacaoRepository.save(movimentacao);

        return new ResponseDTO(true, "Movimentação registrada com sucesso");
    }
}
