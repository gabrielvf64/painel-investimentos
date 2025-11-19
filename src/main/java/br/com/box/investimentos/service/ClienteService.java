package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.ClienteRequest;
import br.com.box.investimentos.dto.response.ClienteResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @Transactional
    public ClienteResponse cadastrar(ClienteRequest request) {
        if (clienteRepository.buscarPorEmail(request.email()) != null) {
            throw new IllegalArgumentException("Email já cadastrado: " + request.email());
        }

        Cliente cliente = new Cliente(
                request.nome(),
                request.email(),
                PerfilRisco.NAO_CLASSIFICADO
        );

        clienteRepository.persist(cliente);
        return new ClienteResponse(cliente.getId(), cliente.getNome(), cliente.getEmail());
    }

    public Cliente buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id);
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente não encontrado para ID: " + id);
        }
        return cliente;
    }
}
