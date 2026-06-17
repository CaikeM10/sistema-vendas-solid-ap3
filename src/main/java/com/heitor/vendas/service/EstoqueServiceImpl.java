package com.heitor.vendas.service;

import com.heitor.vendas.dto.response.EstoqueResponse;
import com.heitor.vendas.exception.EstoqueInsuficienteException;
import com.heitor.vendas.exception.RecursoNaoEncontradoException;
import com.heitor.vendas.model.Estoque;
import com.heitor.vendas.model.Produto;
import com.heitor.vendas.repository.EstoqueRepository;
import com.heitor.vendas.service.interfaces.IEstoqueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EstoqueServiceImpl implements IEstoqueService {

    private final EstoqueRepository estoqueRepository;

    @Override
    @Transactional
    public void iniciarEstoqueParaProduto(Produto produto) {
        Estoque estoque = new Estoque();
        estoque.setProduto(produto);
        estoque.setQuantidade(0);
        estoqueRepository.save(estoque);
    }

    @Override
    public EstoqueResponse consultarEstoque(Long produtoId) {
        Estoque estoque = buscarEstoquePorProdutoId(produtoId);
        return mapearParaResponse(estoque);
    }

    @Override
    @Transactional
    public EstoqueResponse atualizarEstoque(Long produtoId, Integer quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Não é permitido estoque negativo");
        }
        Estoque estoque = buscarEstoquePorProdutoId(produtoId);
        estoque.setQuantidade(quantidade);
        return mapearParaResponse(estoqueRepository.save(estoque));
    }

    @Override
    @Transactional
    public void decrementarEstoque(Long produtoId, Integer quantidade) {
        Estoque estoque = buscarEstoquePorProdutoId(produtoId);
        if (estoque.getQuantidade() < quantidade) {
            throw new EstoqueInsuficienteException(
                    String.format("Produto '%s' possui apenas %d unidade(s) em estoque.", 
                    estoque.getProduto().getNome(), estoque.getQuantidade())
            );
        }
        estoque.setQuantidade(estoque.getQuantidade() - quantidade);
        estoqueRepository.save(estoque);
    }

    @Override
    public List<EstoqueResponse> listarTodos() {
        return estoqueRepository.findAll().stream()
                .map(this::mapearParaResponse)
                .collect(Collectors.toList());
    }

    private Estoque buscarEstoquePorProdutoId(Long produtoId) {
        return estoqueRepository.findByProdutoId(produtoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Estoque não encontrado para o Produto ID: " + produtoId));
    }

    private EstoqueResponse mapearParaResponse(Estoque estoque) {
        return new EstoqueResponse(estoque.getId(), estoque.getProduto().getId(), estoque.getProduto().getNome(), estoque.getQuantidade());
    }
}