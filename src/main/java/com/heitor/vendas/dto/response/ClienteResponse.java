package com.heitor.vendas.dto.response;

import java.time.LocalDateTime;

public record ClienteResponse(Long id, String nome, String email, String cpf, String telefone, LocalDateTime dataCadastro) {}