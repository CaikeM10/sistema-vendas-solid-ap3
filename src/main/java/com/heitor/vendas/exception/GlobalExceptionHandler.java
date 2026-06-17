package com.heitor.vendas.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EstoqueInsuficienteException.class)
    public ResponseEntity<ErroResponse> handleEstoqueInsuficiente(EstoqueInsuficienteException ex) {
        // Usando o número 422 direto e passando o LocalDateTime.now()
        return ResponseEntity.status(422)
                .body(new ErroResponse(422, "Estoque insuficiente", ex.getMessage(), LocalDateTime.now()));
    }

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ResponseEntity<ErroResponse> handleNaoEncontrado(RecursoNaoEncontradoException ex) {
        // Usando o número 404 direto e passando o LocalDateTime.now()
        return ResponseEntity.status(404)
                .body(new ErroResponse(404, "Recurso não encontrado", ex.getMessage(), LocalDateTime.now()));
    }
}