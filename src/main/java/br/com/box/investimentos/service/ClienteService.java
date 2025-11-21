package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.ClienteRequest;
import br.com.box.investimentos.dto.response.ClienteResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.exception.ClienteNaoEncontradoException;
import br.com.box.investimentos.exception.EmailDuplicadoException;
import br.com.box.investimentos.mapper.ClienteMapper;
import br.com.box.investimentos.repository.ClienteRepository;
import io.quarkus.logging.Log;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    private final PerfilRiscoService perfilRiscoService;

    public ClienteService(ClienteRepository clienteRepository,
                          ClienteMapper clienteMapper,
                          PerfilRiscoService perfilRiscoService) {
        this.clienteRepository = clienteRepository;
        this.clienteMapper = clienteMapper;
        this.perfilRiscoService = perfilRiscoService;
    }

    @Transactional
    public ClienteResponse cadastrar(ClienteRequest request) {
        if (clienteRepository.buscarPorEmail(request.email()) != null) {
            throw new EmailDuplicadoException("Email já cadastrado: " + request.email());
        }

        Cliente cliente = clienteMapper.toEntity(request);

        clienteRepository.persist(cliente);

        Log.info("Cliente cadastrado com ID: " + cliente.getId());

        return clienteMapper.toResponse(cliente);
    }

    @Transactional
    public void atualizarPerfil(Long clienteId) {
        Cliente cliente = buscarPorId(clienteId);

        PerfilRisco novoPerfil = perfilRiscoService.definirPerfil(clienteId);

        cliente.setPerfilRisco(novoPerfil);

        clienteRepository.persist(cliente);

        Log.info("Perfil de risco do cliente ID " + clienteId + " atualizado para " + novoPerfil);
    }

    public Cliente buscarPorId(Long id) {
        Cliente cliente = clienteRepository.findById(id);
        if (cliente == null) {
            throw new ClienteNaoEncontradoException("Cliente não encontrado para ID: " + id);
        }
        return cliente;
    }
}
