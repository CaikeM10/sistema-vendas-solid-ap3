package com.heitor.vendas.dto.response;

import java.math.BigDecimal;

public record ItemVendaResponse(Long produtoId, String nomeProduto, Integer quantidade, BigDecimal precoUnitario, BigDecimal subtotal) {}