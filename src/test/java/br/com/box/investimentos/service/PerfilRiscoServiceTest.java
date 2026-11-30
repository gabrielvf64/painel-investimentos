package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.PerfilRiscoResponse;
import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.repository.InvestimentoRepository;
import br.com.box.investimentos.repository.SimulacaoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;

import static br.com.box.investimentos.factory.ClienteFactory.criarClienteValido;
import static br.com.box.investimentos.factory.InvestimentoFactory.criarInvestimento;
import static br.com.box.investimentos.factory.ProdutoFactory.criarProdutoValido;
import static br.com.box.investimentos.factory.SimulacaoFactory.criarSimulacao;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PerfilRiscoServiceTest {

    @Mock
    SimulacaoRepository simulacaoRepository;
    @Mock
    InvestimentoRepository investimentoRepository;
    @Mock
    PerfilRiscoCalculator calculator;
    @Mock
    LiquidezHelper liquidezHelper;

    @InjectMocks
    PerfilRiscoService perfilRiscoService;

    @Test
    void deveAvaliarPerfilComSucesso() {
        Investimento investimento = criarInvestimento(criarClienteValido(), criarProdutoValido());
        Simulacao simulacao = criarSimulacao();

        when(investimentoRepository.findByClienteId(1L)).thenReturn(List.of(investimento));
        when(simulacaoRepository.findByClienteId(1L)).thenReturn(List.of(simulacao));

        when(calculator.calcularRentabilidadeMediaInvestimentos(anyList())).thenReturn(BigDecimal.valueOf(0.1));
        when(calculator.calcularRentabilidadeMediaSimulacoes(anyList())).thenReturn(BigDecimal.valueOf(0.1));
        when(liquidezHelper.temLiquidezDiaria(any())).thenReturn(true);
        when(calculator.calcularPontuacao(any(), anyInt(), any(), anyBoolean())).thenReturn(80);
        when(calculator.classificarPerfil(anyInt())).thenReturn(PerfilRisco.MODERADO);

        PerfilRiscoResponse response = perfilRiscoService.avaliarPerfil(1L);

        assertNotNull(response);
        assertEquals(1L, response.clienteId());
        assertEquals(PerfilRisco.MODERADO.getNome(), response.perfil());
        assertEquals(80, response.pontuacao());
        assertEquals(PerfilRisco.MODERADO.getDescricao(), response.descricao());
    }

    @Test
    void deveDefinirPerfilConservador() {
        when(investimentoRepository.findByClienteId(1L)).thenReturn(List.of());
        when(simulacaoRepository.findByClienteId(1L)).thenReturn(List.of());

        when(calculator.calcularRentabilidadeMediaInvestimentos(anyList())).thenReturn(BigDecimal.ZERO);
        when(calculator.calcularRentabilidadeMediaSimulacoes(anyList())).thenReturn(BigDecimal.ZERO);
        when(calculator.calcularPontuacao(any(), anyInt(), any(), anyBoolean())).thenReturn(20);
        when(calculator.classificarPerfil(anyInt())).thenReturn(PerfilRisco.CONSERVADOR);

        PerfilRisco perfil = perfilRiscoService.definirPerfil(1L);

        assertEquals(PerfilRisco.CONSERVADOR, perfil);
    }

    @Test
    void deveDefinirPerfilAgressivoComLiquidez() {
        Investimento investimento = criarInvestimento(criarClienteValido(), criarProdutoValido());

        when(investimentoRepository.findByClienteId(1L)).thenReturn(List.of(investimento));
        when(simulacaoRepository.findByClienteId(1L)).thenReturn(List.of());

        when(calculator.calcularRentabilidadeMediaInvestimentos(anyList())).thenReturn(BigDecimal.valueOf(0.2));
        when(liquidezHelper.temLiquidezDiaria(any())).thenReturn(true);
        when(calculator.calcularPontuacao(any(), anyInt(), any(), eq(true))).thenReturn(95);
        when(calculator.classificarPerfil(anyInt())).thenReturn(PerfilRisco.AGRESSIVO);

        PerfilRisco perfil = perfilRiscoService.definirPerfil(1L);

        assertEquals(PerfilRisco.AGRESSIVO, perfil);
    }
}
