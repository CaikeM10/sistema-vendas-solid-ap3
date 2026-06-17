package com.heitor.vendas.service;

import com.heitor.vendas.dto.request.ClienteRequest;
import com.heitor.vendas.dto.response.ClienteResponse;
import com.heitor.vendas.exception.RecursoNaoEncontradoException;
import com.heitor.vendas.model.Cliente;
import com.heitor.vendas.repository.ClienteRepository;
import com.heitor.vendas.service.interfaces.IClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteServiceImpl implements IClienteService {

    private final ClienteRepository clienteRepository;

    @Override
    @Transactional
    public ClienteResponse cadastrar(ClienteRequest request) {
        if (clienteRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("E-mail já cadastrado.");
        }
        if (clienteRepository.existsByCpf(request.cpf())) {
            throw new IllegalArgumentException("CPF já cadastrado.");
        }

        Cliente cliente = new Cliente();
        cliente.setNome(request.nome());
        cliente.setEmail(request.email());
        cliente.setCpf(request.cpf());
        cliente.setTelefone(request.telefone());

        return mapearParaResponse(clienteRepository.save(cliente));
    }

    @Override
    public List<ClienteResponse> listarTodos() {
        return clienteRepository.findAll().stream()
                .map(this::mapearParaResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ClienteResponse buscarPorId(Long id) {
        return mapearParaResponse(buscarEntidadePorId(id));
    }

    @Override
    @Transactional
    public ClienteResponse atualizar(Long id, ClienteRequest request) {
        Cliente cliente = buscarEntidadePorId(id);
        
        if (!cliente.getEmail().equals(request.email()) && clienteRepository.existsByEmail(request.email())) {
            throw new IllegalArgumentException("E-mail já cadastrado para outro cliente.");
        }
        if (!cliente.getCpf().equals(request.cpf()) && clienteRepository.existsByCpf(request.cpf())) {
            throw new IllegalArgumentException("CPF já cadastrado para outro cliente.");
        }

        cliente.setNome(request.nome());
        cliente.setEmail(request.email());
        cliente.setCpf(request.cpf());
        cliente.setTelefone(request.telefone());

        return mapearParaResponse(clienteRepository.save(cliente));
    }

    @Override
    @Transactional
    public void remover(Long id) {
        Cliente cliente = buscarEntidadePorId(id);
        clienteRepository.delete(cliente);
    }

    private Cliente buscarEntidadePorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com ID: " + id));
    }

    private ClienteResponse mapearParaResponse(Cliente cliente) {
        return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail(), cliente.getCpf(), cliente.getTelefone(), cliente.getDataCadastro());
    }
}