package com.heitor.vendas.dto.response;

public record EstoqueResponse(Long id, Long produtoId, String nomeProduto, Integer quantidade) {}