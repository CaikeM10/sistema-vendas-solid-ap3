package com.heitor.vendas.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

public record ClienteRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotBlank(message = "O e-mail é obrigatório") 
        @Email(message = "Formato de e-mail inválido") String email,
        @NotBlank(message = "O CPF é obrigatório") 
        @CPF(message = "CPF inválido") String cpf,
        String telefone
) {}