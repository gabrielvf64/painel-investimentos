package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.request.ClienteRequest;
import br.com.box.investimentos.dto.response.ClienteResponse;
import br.com.box.investimentos.entity.Cliente;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.exception.ClienteNaoEncontradoException;
import br.com.box.investimentos.exception.EmailDuplicadoException;
import br.com.box.investimentos.factory.ClienteFactory;
import br.com.box.investimentos.mapper.ClienteMapper;
import br.com.box.investimentos.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    ClienteRepository clienteRepository;
    @Mock
    ClienteMapper clienteMapper;
    @Mock
    PerfilRiscoService perfilRiscoService;

    @InjectMocks
    ClienteService clienteService;

    @Test
    void deveCadastrarClienteComSucesso() {
        ClienteRequest request = ClienteFactory.criarClienteRequestValido();
        Cliente cliente = ClienteFactory.criarClienteValido();
        ClienteResponse response = ClienteFactory.criarClienteResponseValido();

        when(clienteRepository.buscarPorEmail(request.email())).thenReturn(null);
        when(clienteMapper.toEntity(request)).thenReturn(cliente);
        when(clienteMapper.toResponse(cliente)).thenReturn(response);

        ClienteResponse resultado = clienteService.cadastrar(request);

        assertNotNull(resultado);
        assertEquals(response.id(), resultado.id());
        assertEquals(response.email(), resultado.email());
        verify(clienteRepository).persist(cliente);
    }

    @Test
    void deveLancarExcecaoQuandoEmailDuplicado() {
        ClienteRequest request = ClienteFactory.criarClienteRequestComEmail("duplicado@email.com");
        Cliente clienteExistente = ClienteFactory.criarClienteValido();

        when(clienteRepository.buscarPorEmail(request.email())).thenReturn(clienteExistente);

        assertThrows(EmailDuplicadoException.class, () -> clienteService.cadastrar(request));
        verify(clienteRepository, never()).persist((Cliente) any());
    }

    @Test
    void deveAtualizarPerfilComSucesso() {
        Cliente cliente = ClienteFactory.criarClienteValido();
        cliente.setId(1L);

        when(clienteRepository.findById(1L)).thenReturn(cliente);
        when(perfilRiscoService.definirPerfil(1L)).thenReturn(PerfilRisco.AGRESSIVO);

        clienteService.atualizarPerfil(1L);

        assertEquals(PerfilRisco.AGRESSIVO, cliente.getPerfilRisco());
        verify(clienteRepository).persist(cliente);
    }

    @Test
    void deveLancarExcecaoQuandoClienteNaoEncontradoAoAtualizarPerfil() {
        when(clienteRepository.findById(99L)).thenReturn(null);

        assertThrows(ClienteNaoEncontradoException.class, () -> clienteService.atualizarPerfil(99L));
        verify(clienteRepository, never()).persist((Cliente) any());
    }

    @Test
    void deveBuscarClientePorIdComSucesso() {
        Cliente cliente = ClienteFactory.criarClienteValido();
        cliente.setId(1L);

        when(clienteRepository.findById(1L)).thenReturn(cliente);

        Cliente resultado = clienteService.buscarPorId(1L);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Pedro", resultado.getNome());
    }

    @Test
    void deveLancarExcecaoQuandoClienteNaoEncontrado() {
        when(clienteRepository.findById(42L)).thenReturn(null);

        assertThrows(ClienteNaoEncontradoException.class, () -> clienteService.buscarPorId(42L));

    }
}