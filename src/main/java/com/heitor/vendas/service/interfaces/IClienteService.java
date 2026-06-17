package com.heitor.vendas.service.interfaces;

import com.heitor.vendas.dto.request.ClienteRequest;
import com.heitor.vendas.dto.response.ClienteResponse;
import java.util.List;

public interface IClienteService {
    ClienteResponse cadastrar(ClienteRequest request);
    List<ClienteResponse> listarTodos();
    ClienteResponse buscarPorId(Long id);
    ClienteResponse atualizar(Long id, ClienteRequest request);
    void remover(Long id);
}