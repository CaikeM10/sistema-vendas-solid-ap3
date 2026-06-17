package com.heitor.vendas.service.interfaces;

import com.heitor.vendas.dto.request.VendaRequest;
import com.heitor.vendas.dto.response.VendaResponse;
import java.util.List;

public interface IVendaService {
    VendaResponse registrarVenda(VendaRequest request);
    List<VendaResponse> listarTodas();
    VendaResponse buscarPorId(Long id);
    List<VendaResponse> listarPorCliente(Long clienteId);
}