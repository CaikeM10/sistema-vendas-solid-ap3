package com.heitor.vendas.service;

import com.heitor.vendas.dto.request.ProdutoRequest;
import com.heitor.vendas.dto.response.ProdutoResponse;
import com.heitor.vendas.exception.RecursoNaoEncontradoException;
import com.heitor.vendas.model.Produto;
import com.heitor.vendas.repository.ProdutoRepository;
import com.heitor.vendas.service.interfaces.IEstoqueService;
import com.heitor.vendas.service.interfaces.IProdutoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProdutoServiceImpl implements IProdutoService {

    private final ProdutoRepository produtoRepository;
    private final IEstoqueService estoqueService;

    @Override
    @Transactional
    public ProdutoResponse cadastrar(ProdutoRequest request) {
        Produto produto = new Produto();
        produto.setNome(request.nome());
        produto.setDescricao(request.descricao());
        produto.setPreco(request.preco());
        produto.setCategoria(request.categoria());

        produto = produtoRepository.save(produto);
        estoqueService.iniciarEstoqueParaProduto(produto);

        return mapearParaResponse(produto);
    }

    @Override
    public List<ProdutoResponse> listarTodos() {
        return produtoRepository.findAll().stream()
                .map(this::mapearParaResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ProdutoResponse buscarPorId(Long id) {
        Produto produto = buscarEntidadePorId(id);
        return mapearParaResponse(produto);
    }

    @Override
    @Transactional
    public ProdutoResponse atualizar(Long id, ProdutoRequest request) {
        Produto produto = buscarEntidadePorId(id);
        produto.setNome(request.nome());
        produto.setDescricao(request.descricao());
        produto.setPreco(request.preco());
        produto.setCategoria(request.categoria());

        return mapearParaResponse(produtoRepository.save(produto));
    }

    @Override
    @Transactional
    public void remover(Long id) {
        Produto produto = buscarEntidadePorId(id);
        produtoRepository.delete(produto);
    }

    protected Produto buscarEntidadePorId(Long id) {
        return produtoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Produto não encontrado com ID: " + id));
    }

    private ProdutoResponse mapearParaResponse(Produto produto) {
        return new ProdutoResponse(produto.getId(), produto.getNome(), produto.getDescricao(), produto.getPreco(), produto.getCategoria());
    }
}