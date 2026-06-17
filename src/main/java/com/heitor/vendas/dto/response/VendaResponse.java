package com.heitor.vendas.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record VendaResponse(Long id, String nomeCliente, BigDecimal valorTotal, LocalDateTime dataVenda, List<ItemVendaResponse> itens) {}