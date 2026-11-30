package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.SimulacaoResponse;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.exception.ClienteNaoEncontradoException;
import br.com.box.investimentos.mapper.ProdutoMapper;
import br.com.box.investimentos.mapper.SimulacaoMapper;
import br.com.box.investimentos.repository.SimulacaoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static br.com.box.investimentos.factory.ClienteFactory.criarClienteValido;
import static br.com.box.investimentos.factory.ProdutoFactory.criarProdutoResponse;
import static br.com.box.investimentos.factory.ProdutoFactory.criarProdutoValido;
import static br.com.box.investimentos.factory.SimulacaoFactory.*;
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
        var requestInvalido = criarSimulacaoRequestInvalido();

        when(clienteService.buscarPorId(requestInvalido.clienteId()))
                .thenThrow(new ClienteNaoEncontradoException("Cliente não encontrado para ID: " + requestInvalido.clienteId()));

        var exception = assertThrows(ClienteNaoEncontradoException.class,
                () -> simulacaoService.simular(requestInvalido));

        assertNotNull(exception);
        assertEquals("Cliente não encontrado para ID: " + requestInvalido.clienteId(), exception.getMessage());
    }

    @Test
    void deveListarTodasSimulacoesComSucesso() {
        var simulacao = criarSimulacao();
        var historicoResponse = criarSimulacaoHistoricoResponse();

        when(simulacaoRepository.listAll()).thenReturn(List.of(simulacao));
        when(simulacaoMapper.toHistorico(simulacao)).thenReturn(historicoResponse);

        var result = simulacaoService.listarTodas();

        assertEquals(1, result.size());
        assertEquals(historicoResponse, result.get(0));
    }

    @Test
    void deveRetornarListaVaziaQuandoNaoExistemSimulacoes() {
        when(simulacaoRepository.listAll()).thenReturn(List.of());

        var result = simulacaoService.listarTodas();

        assertTrue(result.isEmpty());
    }

    @Test
    void deveListarPorProdutoDiaComDatasValidas() {
        var response = criarSimulacaoPorProdutoDiaResponse();

        when(simulacaoRepository.listarPorProdutoDia(LocalDate.parse("2025-01-01"), LocalDate.parse("2025-01-31"), "CDB"))
                .thenReturn(List.of(response));

        var result = simulacaoService.listarPorProdutoDia("2025-01-01", "2025-01-31", "CDB");

        assertEquals(1, result.size());
        assertEquals(response, result.get(0));
    }

    @Test
    void deveListarPorProdutoDiaComDatasNulas() {
        var response = criarSimulacaoPorProdutoDiaResponse();

        when(simulacaoRepository.listarPorProdutoDia(null, null, "CDB"))
                .thenReturn(List.of(response));

        var result = simulacaoService.listarPorProdutoDia(null, null, "CDB");

        assertEquals(1, result.size());
    }

    @Test
    void deveObterRiscosPorClienteComSucesso() {
        var produto1 = criarProdutoValido();
        produto1.setRisco(RiscoProduto.BAIXO);

        var produto2 = criarProdutoValido();
        produto2.setRisco(RiscoProduto.ALTO);

        var simulacao1 = criarSimulacao();
        simulacao1.setProduto(produto1);

        var simulacao2 = criarSimulacao();
        simulacao2.setProduto(produto2);

        when(simulacaoRepository.findByClienteId(1L)).thenReturn(List.of(simulacao1, simulacao2));

        var result = simulacaoService.obterRiscosPorCliente(1L);

        assertEquals(2, result.size());
        assertTrue(result.contains(RiscoProduto.BAIXO));
        assertTrue(result.contains(RiscoProduto.ALTO));
    }

    @Test
    void deveRetornarListaVaziaQuandoClienteNaoTemSimulacoes() {
        when(simulacaoRepository.findByClienteId(1L)).thenReturn(List.of());

        var result = simulacaoService.obterRiscosPorCliente(1L);

        assertTrue(result.isEmpty());
    }

    @Test
    void deveConverterStringParaLocalDate() {
        var result = simulacaoService.parseDate("2025-01-01");
        assertEquals(LocalDate.of(2025, 1, 1), result);
    }

    @Test
    void deveRetornarNullQuandoStringForNulaOuVazia() {
        assertNull(simulacaoService.parseDate(null));
        assertNull(simulacaoService.parseDate(" "));
    }
}
