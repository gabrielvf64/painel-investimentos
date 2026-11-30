package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.InvestimentoResponse;
import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.exception.ClienteNaoEncontradoException;
import br.com.box.investimentos.exception.ProdutoNaoEncontradoException;
import br.com.box.investimentos.repository.InvestimentoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static br.com.box.investimentos.factory.ClienteFactory.criarClienteValido;
import static br.com.box.investimentos.factory.InvestimentoFactory.criarInvestimento;
import static br.com.box.investimentos.factory.InvestimentoFactory.criarInvestimentoRequestValido;
import static br.com.box.investimentos.factory.ProdutoFactory.criarProdutoValido;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class InvestimentoServiceTest {

    @Mock
    InvestimentoRepository investimentoRepository;

    @Mock
    ProdutoService produtoService;

    @Mock
    ClienteService clienteService;

    @InjectMocks
    InvestimentoService investimentoService;

    @Test
    void deveRealizarInvestimentoComSucesso() {
        var request = criarInvestimentoRequestValido();
        var cliente = criarClienteValido();
        var produto = criarProdutoValido();

        when(clienteService.buscarPorId(request.clienteId())).thenReturn(cliente);
        when(produtoService.buscarPorId(request.produtoId())).thenReturn(produto);

        InvestimentoResponse result = investimentoService.realizarInvestimento(request);

        assertNotNull(result);
        assertEquals(produto.getTipo().name(), result.tipo());

        assertEquals(0, result.valor().compareTo(request.valor()));
        assertEquals(0, produto.getRentabilidade().compareTo(result.rentabilidade()));

        assertEquals(request.data(), result.data());

        verify(investimentoRepository).persist(any(Investimento.class));
        verify(clienteService).atualizarPerfil(cliente.getId());
    }

    @Test
    void deveFalharQuandoClienteNaoEncontrado() {
        var request = criarInvestimentoRequestValido();

        when(clienteService.buscarPorId(request.clienteId()))
                .thenThrow(new ClienteNaoEncontradoException("Cliente não encontrado"));

        assertThrows(ClienteNaoEncontradoException.class,
                () -> investimentoService.realizarInvestimento(request));
    }

    @Test
    void deveFalharQuandoProdutoNaoEncontrado() {
        var request = criarInvestimentoRequestValido();
        var cliente = criarClienteValido();

        when(clienteService.buscarPorId(request.clienteId())).thenReturn(cliente);
        when(produtoService.buscarPorId(request.produtoId()))
                .thenThrow(new ProdutoNaoEncontradoException("Produto não encontrado"));

        assertThrows(ProdutoNaoEncontradoException.class,
                () -> investimentoService.realizarInvestimento(request));
    }

    @Test
    void deveListarHistoricoPorClienteComSucesso() {
        var cliente = criarClienteValido();
        var produto = criarProdutoValido();
        var investimento = criarInvestimento(cliente, produto);

        when(investimentoRepository.findByClienteId(cliente.getId()))
                .thenReturn(List.of(investimento));

        var result = investimentoService.listarHistoricoPorCliente(cliente.getId());

        assertEquals(1, result.size());
        assertEquals(produto.getTipo().name(), result.get(0).tipo());

        assertEquals(0, result.get(0).valor().compareTo(investimento.getValor()));
    }

    @Test
    void deveRetornarListaVaziaQuandoClienteNaoTemInvestimentos() {
        when(investimentoRepository.findByClienteId(1L)).thenReturn(List.of());

        var result = investimentoService.listarHistoricoPorCliente(1L);

        assertTrue(result.isEmpty());
    }

    @Test
    void deveObterRiscosPorClienteComSucesso() {
        var produto1 = criarProdutoValido();
        produto1.setRisco(RiscoProduto.BAIXO);

        var produto2 = criarProdutoValido();
        produto2.setRisco(RiscoProduto.ALTO);

        var cliente = criarClienteValido();
        var investimento1 = criarInvestimento(cliente, produto1);
        var investimento2 = criarInvestimento(cliente, produto2);

        when(investimentoRepository.findByClienteId(cliente.getId()))
                .thenReturn(List.of(investimento1, investimento2));

        var result = investimentoService.obterRiscosPorCliente(cliente.getId());

        assertEquals(2, result.size());
        assertTrue(result.contains(RiscoProduto.BAIXO));
        assertTrue(result.contains(RiscoProduto.ALTO));
    }
}
