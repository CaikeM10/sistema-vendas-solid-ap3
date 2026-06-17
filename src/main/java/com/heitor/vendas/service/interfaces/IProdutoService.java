package com.heitor.vendas.service.interfaces;

import com.heitor.vendas.dto.request.ProdutoRequest;
import com.heitor.vendas.dto.response.ProdutoResponse;
import java.util.List;

public interface IProdutoService {
    ProdutoResponse cadastrar(ProdutoRequest request);
    List<ProdutoResponse> listarTodos();
    ProdutoResponse buscarPorId(Long id);
    ProdutoResponse atualizar(Long id, ProdutoRequest request);
    void remover(Long id);
}