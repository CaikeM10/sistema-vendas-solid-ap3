package com.heitor.vendas.dto.response;

import com.heitor.vendas.model.Categoria;
import java.math.BigDecimal;

public record ProdutoResponse(Long id, String nome, String descricao, BigDecimal preco, Categoria categoria) {}