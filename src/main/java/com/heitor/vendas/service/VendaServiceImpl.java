package com.heitor.vendas.service;

import com.heitor.vendas.dto.request.ItemVendaRequest;
import com.heitor.vendas.dto.request.VendaRequest;
import com.heitor.vendas.dto.response.ItemVendaResponse;
import com.heitor.vendas.dto.response.VendaResponse;
import com.heitor.vendas.exception.RecursoNaoEncontradoException;
import com.heitor.vendas.model.Cliente;
import com.heitor.vendas.model.ItemVenda;
import com.heitor.vendas.model.Produto;
import com.heitor.vendas.model.Venda;
import com.heitor.vendas.repository.ClienteRepository;
import com.heitor.vendas.repository.ProdutoRepository;
import com.heitor.vendas.repository.VendaRepository;
import com.heitor.vendas.service.interfaces.CalculadoraVenda;
import com.heitor.vendas.service.interfaces.IEstoqueService;
import com.heitor.vendas.service.interfaces.IVendaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service // <--- Essa é a palavra mágica que o Spring estava sentindo falta!
@RequiredArgsConstructor
public class VendaServiceImpl implements IVendaService {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    private final IEstoqueService estoqueService;
    private final CalculadoraVenda calculadoraVenda;

    @Override
    @Transactional
    public VendaResponse registrarVenda(VendaRequest request) {
        Cliente cliente = clienteRepository.findById(request.clienteId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado."));

        Venda venda = new Venda();
        venda.setCliente(cliente);
        
        List<ItemVenda> itens = new ArrayList<>();
        
        for (ItemVendaRequest itemReq : request.itens()) {
            Produto produto = produtoRepository.findById(itemReq.produtoId())
                    .orElseThrow(() -> new RecursoNaoEncontradoException("Produto ID " + itemReq.produtoId() + " não encontrado."));

            estoqueService.decrementarEstoque(produto.getId(), itemReq.quantidade());

            ItemVenda itemVenda = new ItemVenda();
            itemVenda.setVenda(venda);
            itemVenda.setProduto(produto);
            itemVenda.setQuantidade(itemReq.quantidade());
            itemVenda.setPrecoUnitario(produto.getPreco());

            itens.add(itemVenda);
        }

        venda.setItens(itens);
        venda.setValorTotal(calculadoraVenda.calcularTotal(itens));

        return mapearParaResponse(vendaRepository.save(venda));
    }

    @Override
    public List<VendaResponse> listarTodas() {
        return vendaRepository.findAll().stream()
                .map(this::mapearParaResponse)
                .collect(Collectors.toList());
    }

    @Override
    public VendaResponse buscarPorId(Long id) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Venda não encontrada."));
        return mapearParaResponse(venda);
    }

    @Override
    public List<VendaResponse> listarPorCliente(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new RecursoNaoEncontradoException("Cliente não encontrado.");
        }
        return vendaRepository.findByClienteId(clienteId).stream()
                .map(this::mapearParaResponse)
                .collect(Collectors.toList());
    }

    private VendaResponse mapearParaResponse(Venda venda) {
        List<ItemVendaResponse> itensResponse = venda.getItens().stream()
                .map(i -> new ItemVendaResponse(
                        i.getProduto().getId(),
                        i.getProduto().getNome(),
                        i.getQuantidade(),
                        i.getPrecoUnitario(),
                        i.getPrecoUnitario().multiply(BigDecimal.valueOf(i.getQuantidade()))
                )).collect(Collectors.toList());

        return new VendaResponse(venda.getId(), venda.getCliente().getNome(), venda.getValorTotal(), venda.getDataVenda(), itensResponse);
    }
}