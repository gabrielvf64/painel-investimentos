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

    private final SimulacaoRepository simulacaoRepository;
    private final InvestimentoRepository investimentoRepository;
    private final PerfilRiscoCalculator calculator;

    public PerfilRiscoService(SimulacaoRepository simulacaoRepository,
                              InvestimentoRepository investimentoRepository) {
        this.simulacaoRepository = simulacaoRepository;
        this.investimentoRepository = investimentoRepository;
        this.calculator = new PerfilRiscoCalculator();
    }

    public PerfilRiscoResponse avaliarPerfil(Long clienteId) {
        List<Investimento> investimentos = investimentoRepository.findByClienteId(clienteId);
        List<Simulacao> simulacoes = simulacaoRepository.findByClienteId(clienteId);

        BigDecimal volumeInvestido = investimentos.stream()
                .map(Investimento::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal volumeSimulado = simulacoes.stream()
                .map(Simulacao::getValor)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        int quantidadeInvestimentos = investimentos.size();
        int quantidadeSimulacoes = simulacoes.size();

        BigDecimal rentabilidadeMediaInvestimentos = calculator.calcularRentabilidadeMediaInvestimentos(investimentos);
        BigDecimal rentabilidadeMediaSimulacoes = calculator.calcularRentabilidadeMediaSimulacoes(simulacoes);

        int scoreInvestimentos = calculator.calcularPontuacao(volumeInvestido, quantidadeInvestimentos, rentabilidadeMediaInvestimentos);
        int scoreSimulacoes = calculator.calcularPontuacao(volumeSimulado, quantidadeSimulacoes, rentabilidadeMediaSimulacoes);

        // Pesos: 75% investimentos reais, 25% simulações
        int scoreFinal = (int) Math.round(scoreInvestimentos * 0.75 + scoreSimulacoes * 0.25);

        PerfilRisco perfil = calculator.classificarPerfil(scoreFinal);

        return new PerfilRiscoResponse(clienteId, perfil.getNome(), scoreFinal, perfil.getDescricao());
    }
}
