package br.com.box.investimentos.service;

import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.factory.InvestimentoFactory;
import br.com.box.investimentos.factory.ProdutoFactory;
import br.com.box.investimentos.factory.SimulacaoFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PerfilRiscoCalculatorTest {

    private final PerfilRiscoCalculator calculator = new PerfilRiscoCalculator();

    @Test
    void deveCalcularPontuacaoComLiquidez() {
        int score = calculator.calcularPontuacao(
                BigDecimal.valueOf(200_000),
                40,
                BigDecimal.valueOf(0.15),
                true
        );
        assertTrue(score > 70 && score <= 100);
    }

    @Test
    void deveLancarExcecaoQuandoVolumeNulo() {
        assertThrows(NullPointerException.class,
                () -> calculator.calcularPontuacao(null, 10, BigDecimal.valueOf(0.1), true));
    }

    @Test
    void deveLancarExcecaoQuandoRentabilidadeNula() {
        assertThrows(NullPointerException.class,
                () -> calculator.calcularPontuacao(BigDecimal.valueOf(10_000), 10, null, true));
    }

    @Test
    void deveCalcularRentabilidadeMediaInvestimentos() {
        Investimento inv1 = InvestimentoFactory.criarInvestimentoComValor(BigDecimal.valueOf(1000),
                ProdutoFactory.criarProdutoComRisco(br.com.box.investimentos.enums.RiscoProduto.BAIXO));
        inv1.getProduto().setRentabilidade(BigDecimal.valueOf(0.10));

        Investimento inv2 = InvestimentoFactory.criarInvestimentoComValor(BigDecimal.valueOf(2000),
                ProdutoFactory.criarProdutoComRisco(br.com.box.investimentos.enums.RiscoProduto.MEDIO));
        inv2.getProduto().setRentabilidade(BigDecimal.valueOf(0.20));

        BigDecimal media = calculator.calcularRentabilidadeMediaInvestimentos(List.of(inv1, inv2));
        assertEquals(BigDecimal.valueOf(0.20).setScale(2), media.setScale(2));
    }

    @Test
    void deveCalcularRentabilidadeMediaSimulacoes() {
        Simulacao sim1 = SimulacaoFactory.criarSimulacaoComValor(BigDecimal.valueOf(1000),
                ProdutoFactory.criarProdutoComRisco(br.com.box.investimentos.enums.RiscoProduto.BAIXO));
        sim1.getProduto().setRentabilidade(BigDecimal.valueOf(0.05));

        Simulacao sim2 = SimulacaoFactory.criarSimulacaoComValor(BigDecimal.valueOf(2000),
                ProdutoFactory.criarProdutoComRisco(br.com.box.investimentos.enums.RiscoProduto.MEDIO));
        sim2.getProduto().setRentabilidade(BigDecimal.valueOf(0.15));

        BigDecimal media = calculator.calcularRentabilidadeMediaSimulacoes(List.of(sim1, sim2));
        assertEquals(BigDecimal.valueOf(0.10).setScale(2), media.setScale(2));
    }

    @ParameterizedTest
    @CsvSource({
            "20, CONSERVADOR",
            "50, MODERADO",
            "90, AGRESSIVO",
            "150, NAO_CLASSIFICADO"
    })
    void deveClassificarPerfilCorretamente(int score, PerfilRisco esperado) {
        assertEquals(esperado, calculator.classificarPerfil(score));
    }
}
