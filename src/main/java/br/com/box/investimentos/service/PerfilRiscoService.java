package br.com.box.investimentos.service;

import br.com.box.investimentos.dto.response.PerfilRiscoResponse;
import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.repository.InvestimentoRepository;
import br.com.box.investimentos.repository.SimulacaoRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.util.List;

@ApplicationScoped
public class PerfilRiscoService {

    public static final String CONSERVADOR = "Conservador";
    public static final String MODERADO = "Moderado";
    public static final String AGRESSIVO = "Agressivo";
    public static final String DESCRICAO_PERFIL_CONSERVADOR = "Perfil com foco em segurança e liquidez, baixa movimentação e aversão a risco.";
    public static final String DESCRICAO_PERFIL_MODERADO = "Perfil equilibrado entre segurança e rentabilidade.";
    public static final String DESCRICAO_PERFIL_AGRESSIVO = "Perfil que busca alta rentabilidade e aceita maior risco e volatilidade.";
    public static final String DESCRICAO_PERFIL_NAO_CLASSIFICADO = "Perfil não classificado.";

    private final SimulacaoRepository simulacaoRepository;
    private final InvestimentoRepository investimentoRepository;

    public PerfilRiscoService(SimulacaoRepository simulacaoRepository,
                              InvestimentoRepository investimentoRepository) {
        this.simulacaoRepository = simulacaoRepository;
        this.investimentoRepository = investimentoRepository;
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

        BigDecimal rentabilidadeMediaInvestimentos = calcularRentabilidadeMediaInvestimentos(investimentos);
        BigDecimal rentabilidadeMediaSimulacoes = calcularRentabilidadeMediaSimulacoes(simulacoes);

        int scoreInvestimentos = calcularPontuacao(volumeInvestido, quantidadeInvestimentos, rentabilidadeMediaInvestimentos);
        int scoreSimulacoes = calcularPontuacao(volumeSimulado, quantidadeSimulacoes, rentabilidadeMediaSimulacoes);

        // Pesos definidos: 75% para investimentos reais, 25% para simulações
        int scoreFinal = (int) Math.round(scoreInvestimentos * 0.75 + scoreSimulacoes * 0.25);

        String perfil = classificarPerfil(scoreFinal);
        String descricao = getDescricaoPerfil(perfil);

        return new PerfilRiscoResponse(clienteId, perfil, scoreFinal, descricao);
    }

    private BigDecimal calcularRentabilidadeMediaInvestimentos(List<Investimento> investimentos) {
        BigDecimal soma = BigDecimal.ZERO;
        int count = 0;
        for (Investimento investimento : investimentos) {
            if (investimento.getProduto() != null && investimento.getProduto().getRentabilidade() != null) {
                soma = soma.add(investimento.getProduto().getRentabilidade());
                count++;
            }
        }
        return count == 0 ? BigDecimal.ZERO : soma.divide(BigDecimal.valueOf(count), BigDecimal.ROUND_HALF_UP);
    }

    private BigDecimal calcularRentabilidadeMediaSimulacoes(List<Simulacao> simulacoes) {
        BigDecimal soma = BigDecimal.ZERO;
        int count = 0;
        for (Simulacao simulacao : simulacoes) {
            if (simulacao.getProduto() != null && simulacao.getProduto().getRentabilidade() != null) {
                soma = soma.add(simulacao.getProduto().getRentabilidade());
                count++;
            }
        }
        return count == 0 ? BigDecimal.ZERO : soma.divide(BigDecimal.valueOf(count), BigDecimal.ROUND_HALF_UP);
    }

    private int calcularPontuacao(BigDecimal volumeTotal, int quantidadeMovimentacoes, BigDecimal rentabilidadeMedia) {
        double scoreVolume = Math.min(volumeTotal.doubleValue() / 100_000.0, 1.0) * 40.0;
        double scoreFrequencia = Math.min(quantidadeMovimentacoes / 30.0, 1.0) * 30.0;
        double scoreRentabilidade = Math.min(rentabilidadeMedia.doubleValue() / 0.20, 1.0) * 30.0;

        int total = (int) Math.round(scoreVolume + scoreFrequencia + scoreRentabilidade);
        return Math.max(0, Math.min(100, total));
    }

    private String classificarPerfil(int score) {
        if (score < 40) return CONSERVADOR;
        if (score < 70) return MODERADO;
        return AGRESSIVO;
    }

    private String getDescricaoPerfil(String perfil) {
        return switch (perfil) {
            case CONSERVADOR -> DESCRICAO_PERFIL_CONSERVADOR;
            case MODERADO -> DESCRICAO_PERFIL_MODERADO;
            case AGRESSIVO -> DESCRICAO_PERFIL_AGRESSIVO;
            default -> DESCRICAO_PERFIL_NAO_CLASSIFICADO;
        };
    }
}