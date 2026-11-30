package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.PerfilRiscoResponse;
import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.enums.PerfilRisco;
import br.com.box.investimentos.repository.InvestimentoRepository;
import br.com.box.investimentos.repository.SimulacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class PerfilRiscoService {

    private static final double PERCENTUAL_PESO_INVESTIMENTOS = 0.85;
    private static final double PERCENTUAL_PESO_SIMULACOES = 0.15;

    private final SimulacaoRepository simulacaoRepository;
    private final InvestimentoRepository investimentoRepository;
    private final PerfilRiscoCalculator calculator;
    private final LiquidezHelper liquidezHelper;

    public PerfilRiscoService(SimulacaoRepository simulacaoRepository,
                              InvestimentoRepository investimentoRepository,
                              PerfilRiscoCalculator calculator,
                              LiquidezHelper liquidezHelper) {
        this.simulacaoRepository = simulacaoRepository;
        this.investimentoRepository = investimentoRepository;
        this.calculator = calculator;
        this.liquidezHelper = liquidezHelper;
    }

    public PerfilRiscoResponse avaliarPerfil(Long clienteId) {
        int scoreFinal = calcularScoreFinal(clienteId);

        PerfilRisco perfil = calculator.classificarPerfil(scoreFinal);

        return new PerfilRiscoResponse(
                clienteId,
                perfil.getNome(),
                scoreFinal,
                perfil.getDescricao()
        );
    }

    public PerfilRisco definirPerfil(Long clienteId) {
        int scoreFinal = calcularScoreFinal(clienteId);
        return calculator.classificarPerfil(scoreFinal);
    }

    private int calcularScoreFinal(Long clienteId) {
        List<Investimento> investimentos = investimentoRepository.findByClienteId(clienteId);
        List<Simulacao> simulacoes = simulacaoRepository.findByClienteId(clienteId);

        int scoreInvestimentos = calcularScoreInvestimentos(investimentos);
        int scoreSimulacoes = calcularScoreSimulacoes(simulacoes);

        return (int) Math.round(scoreInvestimentos * PERCENTUAL_PESO_INVESTIMENTOS +
                scoreSimulacoes * PERCENTUAL_PESO_SIMULACOES
        );
    }

    private int calcularScoreInvestimentos(List<Investimento> investimentos) {
        BigDecimal volumeInvestido = investimentos.stream()
                .map(Investimento::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int quantidadeInvestimentos = investimentos.size();

        BigDecimal rentabilidadeMedia = calculator.calcularRentabilidadeMediaInvestimentos(investimentos);

        boolean prefereLiquidez = investimentos.stream()
                .anyMatch(investimento -> investimento.getProduto() != null && liquidezHelper.temLiquidezDiaria(investimento.getProduto()));

        return calculator.calcularPontuacao(volumeInvestido, quantidadeInvestimentos, rentabilidadeMedia, prefereLiquidez);
    }

    private int calcularScoreSimulacoes(List<Simulacao> simulacoes) {
        BigDecimal volumeSimulado = simulacoes.stream()
                .map(Simulacao::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int quantidadeSimulacoes = simulacoes.size();

        BigDecimal rentabilidadeMedia = calculator.calcularRentabilidadeMediaSimulacoes(simulacoes);

        boolean prefereLiquidez = simulacoes.stream()
                .anyMatch(simulacao -> simulacao.getProduto() != null && liquidezHelper.temLiquidezDiaria(simulacao.getProduto()));

        return calculator.calcularPontuacao(volumeSimulado, quantidadeSimulacoes, rentabilidadeMedia, prefereLiquidez);
    }
}
