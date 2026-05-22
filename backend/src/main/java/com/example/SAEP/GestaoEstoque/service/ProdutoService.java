package com.example.SAEP.GestaoEstoque.service;

import com.example.SAEP.GestaoEstoque.dto.movimentacao.MovimentacaoEstoqueDTO;
import com.example.SAEP.GestaoEstoque.dto.produto.CreateProdutoDTO;
import com.example.SAEP.GestaoEstoque.dto.produto.GetProdutoDTO;
import com.example.SAEP.GestaoEstoque.dto.produto.UpdateProdutoDTO;
import com.example.SAEP.GestaoEstoque.entity.Categoria;
import com.example.SAEP.GestaoEstoque.entity.Produto;
import com.example.SAEP.GestaoEstoque.exceptions.produto.EstoqueInsuficienteException;
import com.example.SAEP.GestaoEstoque.exceptions.produto.ProdutoNotFoundException;
import com.example.SAEP.GestaoEstoque.exceptions.user.BusinessException;
import com.example.SAEP.GestaoEstoque.repository.CategoriaRepository;
import com.example.SAEP.GestaoEstoque.repository.ProdutoRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public List<GetProdutoDTO> findAll() {
        return produtoRepository.findAllByAtivoTrueOrderByNomeAsc()
                .stream()
                .map(GetProdutoDTO::new)
                .toList();
    }
    public GetProdutoDTO findById(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));
        return new GetProdutoDTO(produto);
    }

    public GetProdutoDTO create(CreateProdutoDTO dto) {
        Categoria categoria = categoriaRepository.findById(dto.categoriaId())
                .orElseThrow(() -> new BusinessException("Categoria não encontrada com id: " + dto.categoriaId()));

        Produto produto = new Produto();
        produto.setNome(dto.nome());
        produto.setCategoria(categoria);
        produto.setDescricao(dto.descricao());
        produto.setTensao(dto.tensao());
        produto.setConectividade(dto.conectividade());
        produto.setArmazenamento(dto.armazenamento());
        produto.setDimensao(dto.dimensao());
        produto.setResolucao(dto.resolucao());
        produto.setQuantEstoque(dto.quantidadeAtual());
        produto.setEstoqueMin(dto.estoqueMinimo());

        return new GetProdutoDTO(produtoRepository.save(produto));
    }

    public GetProdutoDTO updateCampos(Long id, UpdateProdutoDTO dto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));

        if (dto.nome() != null) produto.setNome(dto.nome());
        if (dto.descricao() != null) produto.setDescricao(dto.descricao());
        if (dto.tensao() != null) produto.setTensao(dto.tensao());
        if (dto.conectividade() != null) produto.setConectividade(dto.conectividade());
        if (dto.armazenamento() != null) produto.setArmazenamento(dto.armazenamento());
        if (dto.dimensao() != null) produto.setDimensao(dto.dimensao());
        if (dto.resolucao() != null) produto.setResolucao(dto.resolucao());
        if (dto.quantEstoque() != null) produto.setQuantEstoque(dto.quantEstoque());
        if (dto.estoqueMin() != null) produto.setEstoqueMin(dto.estoqueMin());
        if (dto.idCategoria() != null) {
            Categoria categoria = categoriaRepository.findById(dto.idCategoria())
                    .orElseThrow(() -> new BusinessException("Categoria não encontrada com id: " + dto.idCategoria()));
            produto.setCategoria(categoria);
        }

        return new GetProdutoDTO(produtoRepository.save(produto));
    }

    public GetProdutoDTO entrada(Long id, MovimentacaoEstoqueDTO dto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));

        produto.setQuantEstoque(produto.getQuantEstoque() + dto.quantidade());
        return new GetProdutoDTO(produtoRepository.save(produto));
    }

    public GetProdutoDTO saida(Long id, MovimentacaoEstoqueDTO dto) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));

        long disponivelParaRetirada = produto.getQuantEstoque() - produto.getEstoqueMin();
        if (dto.quantidade() > disponivelParaRetirada) {
            throw new EstoqueInsuficienteException();
        }

        produto.setQuantEstoque(produto.getQuantEstoque() - dto.quantidade());
        return new GetProdutoDTO(produtoRepository.save(produto));
    }

    public void delete(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ProdutoNotFoundException(id));
        produto.setAtivo(false);
        produtoRepository.save(produto);
    }
}