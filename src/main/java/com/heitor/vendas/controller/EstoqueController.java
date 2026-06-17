package com.heitor.vendas.controller;

import com.heitor.vendas.dto.request.EstoqueRequest;
import com.heitor.vendas.dto.response.EstoqueResponse;
import com.heitor.vendas.service.interfaces.IEstoqueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/estoque")
@RequiredArgsConstructor
public class EstoqueController {

    private final IEstoqueService estoqueService;

    @GetMapping
    public ResponseEntity<List<EstoqueResponse>> listarTodos() {
        return ResponseEntity.ok(estoqueService.listarTodos());
    }

    @GetMapping("/{produtoId}")
    public ResponseEntity<EstoqueResponse> consultarEstoque(@PathVariable Long produtoId) {
        return ResponseEntity.ok(estoqueService.consultarEstoque(produtoId));
    }

    @PutMapping("/{produtoId}")
    public ResponseEntity<EstoqueResponse> atualizarEstoque(
            @PathVariable Long produtoId, 
            @Valid @RequestBody EstoqueRequest request) {
        return ResponseEntity.ok(estoqueService.atualizarEstoque(produtoId, request.quantidade()));
    }
}