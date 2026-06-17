package com.heitor.vendas.service.interfaces;

import com.heitor.vendas.model.ItemVenda;
import java.math.BigDecimal;
import java.util.List;

public interface CalculadoraVenda {
    BigDecimal calcularTotal(List<ItemVenda> itens);
}