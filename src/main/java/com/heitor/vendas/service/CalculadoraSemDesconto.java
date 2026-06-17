package com.heitor.vendas.service;

import com.heitor.vendas.model.ItemVenda;
import com.heitor.vendas.service.interfaces.CalculadoraVenda;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component // <--- Essa é a anotação que cria o "bean" que o Spring está pedindo!
public class CalculadoraSemDesconto implements CalculadoraVenda {
    
    @Override
    public BigDecimal calcularTotal(List<ItemVenda> itens) {
        return itens.stream()
                .map(i -> i.getPrecoUnitario().multiply(BigDecimal.valueOf(i.getQuantidade())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}