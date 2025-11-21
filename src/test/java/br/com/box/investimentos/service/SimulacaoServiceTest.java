package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.exception.ClienteNaoEncontradoException;
import br.com.box.investimentos.factory.TestDataFactory;
import br.com.box.investimentos.mapper.ProdutoMapper;
import br.com.box.investimentos.mapper.SimulacaoMapper;
import br.com.box.investimentos.repository.SimulacaoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static br.com.box.investimentos.factory.TestDataFactory.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class SimulacaoServiceTest {

    @Mock
    SimulacaoRepository simulacaoRepository;
    @Mock
    SimulacaoMapper simulacaoMapper;
    @Mock
    SimulacaoCalculator simulacaoCalculator;
    @Mock
    ProdutoService produtoService;
    @Mock
    ClienteService clienteService;
    @Mock
    ProdutoMapper produtoMapper;

    @InjectMocks
    SimulacaoService simulacaoService;

    @Test
    void deveSimularInvestimentoComSucesso() {
        var request = criarSimulacaoRequestValido();
        var cliente = criarClienteValido();
        var produto = criarProdutoValido();
        var simulacao = criarSimulacao();
        var produtoResponse = criarProdutoResponse();
        var simulacaoResponse = criarSimulacaoResponse();

        when(clienteService.buscarPorId(1L)).thenReturn(cliente);
        when(produtoService.buscarPorTipo(request.tipoProduto())).thenReturn(produto);
        when(simulacaoCalculator.calcularRentabilidadeProporcional(produto.getRentabilidade(), request.prazoMeses()))
                .thenReturn(BigDecimal.valueOf(0.05));

        when(simulacaoCalculator.calcularValorFinal(request.valor(), produto.getRentabilidade(), request.prazoMeses()))
                .thenReturn(BigDecimal.valueOf(1050));

        when(simulacaoMapper.toEntity(cliente, produto, request, BigDecimal.valueOf(1050), BigDecimal.valueOf(0.05)))
                .thenReturn(simulacao);

        when(produtoMapper.toResponse(produto)).thenReturn(produtoResponse);

        when(simulacaoMapper.toResponse(produtoResponse, BigDecimal.valueOf(1050), BigDecimal.valueOf(0.05), 12, simulacao.getDataSimulacao()))
                .thenReturn(simulacaoResponse);


        SimulacaoResponse result = simulacaoService.simular(request);


        assertNotNull(result);
        assertNotNull(result.produtoValidado());
        assertNotNull(result.resultadoSimulacao());
        assertNotNull(result.dataSimulacao());

        verify(simulacaoRepository).persist(simulacao);
        verify(clienteService).atualizarPerfil(1L);
    }

    @Test
    void deveFalharQuandoClienteNaoEncontrado() {
        var requestInvalido = TestDataFactory.criarSimulacaoRequestInvalido();

        when(clienteService.buscarPorId(requestInvalido.clienteId()))
                .thenThrow(new ClienteNaoEncontradoException("Cliente não encontrado para ID: " + requestInvalido.clienteId()));

        var exception = assertThrows(ClienteNaoEncontradoException.class,
                () -> simulacaoService.simular(requestInvalido));

        assertNotNull(exception);
        assertEquals("Cliente não encontrado para ID: " + requestInvalido.clienteId(), exception.getMessage());
    }
}
