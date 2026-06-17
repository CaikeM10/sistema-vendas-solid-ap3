package com.heitor.vendas.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record EstoqueRequest(
        @NotNull(message = "A quantidade é obrigatória") 
        @PositiveOrZero(message = "A quantidade não pode ser negativa") Integer quantidade
) {}    