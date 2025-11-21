package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.ProdutoResponse;
import br.com.box.investimentos.entity.Produto;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.enums.RiscoProduto;
import br.com.box.investimentos.enums.TipoProduto;
import br.com.box.investimentos.exception.ProdutoNaoEncontradoException;
import br.com.box.investimentos.mapper.ProdutoMapper;
import br.com.box.investimentos.repository.ProdutoRepository;
import io.quarkus.hibernate.orm.panache.PanacheQuery;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.stream.Stream;

import static br.com.box.investimentos.factory.TestDataFactory.criarProdutoResponse;
import static br.com.box.investimentos.factory.TestDataFactory.criarProdutoValido;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    ProdutoRepository produtoRepository;
    @Mock
    ProdutoMapper produtoMapper;
    @Mock
    PerfilRiscoService perfilRiscoService;
    @Mock
    InvestimentoService investimentoService;
    @Mock
    SimulacaoService simulacaoService;

    @InjectMocks
    ProdutoService produtoService;

    // --- buscarPorTipo ---
    @Test
    void deveBuscarProdutoPorTipoComSucesso() {
        Produto produto = criarProdutoValido();
        when(produtoRepository.findByTipo(TipoProduto.CDB)).thenReturn(produto);

        Produto result = produtoService.buscarPorTipo(TipoProduto.CDB);

        assertNotNull(result);
        assertEquals(TipoProduto.CDB, result.getTipo());
    }

    @Test
    void deveFalharQuandoProdutoPorTipoNaoEncontrado() {
        when(produtoRepository.findByTipo(TipoProduto.CDB)).thenReturn(null);

        assertThrows(ProdutoNaoEncontradoException.class,
                () -> produtoService.buscarPorTipo(TipoProduto.CDB));
    }


    @Test
    void deveBuscarProdutoPorIdComSucesso() {
        Produto produto = criarProdutoValido();
        when(produtoRepository.findById(produto.getId())).thenReturn(produto);

        Produto result = produtoService.buscarPorId(produto.getId());

        assertNotNull(result);
        assertEquals(produto.getId(), result.getId());
    }

    @Test
    void deveFalharQuandoProdutoPorIdNaoEncontrado() {
        when(produtoRepository.findById(99L)).thenReturn(null);

        assertThrows(ProdutoNaoEncontradoException.class,
                () -> produtoService.buscarPorId(99L));
    }


    @Test
    void deveRecomendarProdutosParaPerfilConservador() {
        Produto produtoBaixoRisco = criarProdutoValido();
        ProdutoResponse response = criarProdutoResponse();

        PanacheQuery<Produto> queryMock = mock(PanacheQuery.class);
        when(queryMock.stream()).thenReturn(Stream.of(produtoBaixoRisco));
        when(produtoRepository.findAll()).thenReturn(queryMock);

        when(perfilRiscoService.definirPerfil(1L)).thenReturn(PerfilRisco.CONSERVADOR);
        when(investimentoService.obterRiscosPorCliente(1L)).thenReturn(List.of());
        when(simulacaoService.obterRiscosPorCliente(1L)).thenReturn(List.of());
        when(produtoMapper.toResponse(produtoBaixoRisco)).thenReturn(response);

        List<ProdutoResponse> result = produtoService.recomendarPorPerfil(1L);

        assertEquals(1, result.size());
        assertEquals(RiscoProduto.BAIXO, result.get(0).risco());
    }

    @Test
    void deveRecomendarProdutosParaPerfilModeradoComHistorico() {
        Produto produtoMedioRisco = criarProdutoValido();
        produtoMedioRisco.setRisco(RiscoProduto.MEDIO);
        ProdutoResponse response = new ProdutoResponse(
                produtoMedioRisco.getId(),
                produtoMedioRisco.getNome(),
                produtoMedioRisco.getTipo(),
                produtoMedioRisco.getRentabilidade(),
                produtoMedioRisco.getRisco()
        );

        PanacheQuery<Produto> queryMock = mock(PanacheQuery.class);
        when(queryMock.stream()).thenReturn(Stream.of(produtoMedioRisco));
        when(produtoRepository.findAll()).thenReturn(queryMock);

        when(perfilRiscoService.definirPerfil(1L)).thenReturn(PerfilRisco.MODERADO);
        when(investimentoService.obterRiscosPorCliente(1L)).thenReturn(List.of(RiscoProduto.MEDIO));
        when(simulacaoService.obterRiscosPorCliente(1L)).thenReturn(List.of());
        when(produtoMapper.toResponse(produtoMedioRisco)).thenReturn(response);

        List<ProdutoResponse> result = produtoService.recomendarPorPerfil(1L);

        assertEquals(1, result.size());
        assertEquals(RiscoProduto.MEDIO, result.get(0).risco());
    }

    @Test
    void deveRecomendarProdutosParaPerfilAgressivo() {
        Produto produtoAltoRisco = criarProdutoValido();
        produtoAltoRisco.setRisco(RiscoProduto.ALTO);
        ProdutoResponse response = new ProdutoResponse(
                produtoAltoRisco.getId(),
                produtoAltoRisco.getNome(),
                produtoAltoRisco.getTipo(),
                produtoAltoRisco.getRentabilidade(),
                produtoAltoRisco.getRisco()
        );

        PanacheQuery<Produto> queryMock = mock(PanacheQuery.class);
        when(queryMock.stream()).thenReturn(Stream.of(produtoAltoRisco));
        when(produtoRepository.findAll()).thenReturn(queryMock);

        when(perfilRiscoService.definirPerfil(1L)).thenReturn(PerfilRisco.AGRESSIVO);
        when(investimentoService.obterRiscosPorCliente(1L)).thenReturn(List.of());
        when(simulacaoService.obterRiscosPorCliente(1L)).thenReturn(List.of());
        when(produtoMapper.toResponse(produtoAltoRisco)).thenReturn(response);

        List<ProdutoResponse> result = produtoService.recomendarPorPerfil(1L);

        assertEquals(1, result.size());
        assertEquals(RiscoProduto.ALTO, result.get(0).risco());
    }

    @Test
    void deveFalharQuandoNaoExistemProdutosRecomendados() {
        PanacheQuery<Produto> queryMock = mock(PanacheQuery.class);
        when(queryMock.stream()).thenReturn(Stream.empty());
        when(produtoRepository.findAll()).thenReturn(queryMock);

        when(perfilRiscoService.definirPerfil(1L)).thenReturn(PerfilRisco.AGRESSIVO);
        when(investimentoService.obterRiscosPorCliente(1L)).thenReturn(List.of());
        when(simulacaoService.obterRiscosPorCliente(1L)).thenReturn(List.of());

        assertThrows(ProdutoNaoEncontradoException.class,
                () -> produtoService.recomendarPorPerfil(1L));
    }
}
