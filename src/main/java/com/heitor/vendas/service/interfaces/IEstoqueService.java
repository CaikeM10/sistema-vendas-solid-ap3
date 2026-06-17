package com.heitor.vendas.service.interfaces;

import com.heitor.vendas.dto.response.EstoqueResponse;
import com.heitor.vendas.model.Produto;
import java.util.List;

public interface IEstoqueService {
    void iniciarEstoqueParaProduto(Produto produto);
    EstoqueResponse consultarEstoque(Long produtoId);
    EstoqueResponse atualizarEstoque(Long produtoId, Integer quantidade);
    void decrementarEstoque(Long produtoId, Integer quantidade);
    List<EstoqueResponse> listarTodos();
}