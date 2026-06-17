package com.heitor.vendas.dto.request;

import com.heitor.vendas.model.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public record ProdutoRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        String descricao,
        @NotNull(message = "O preço é obrigatório") 
        @Positive(message = "O preço deve ser maior que zero") BigDecimal preco,
        @NotNull(message = "A categoria é obrigatória") Categoria categoria
) {}