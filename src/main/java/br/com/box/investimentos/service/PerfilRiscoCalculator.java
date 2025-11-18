package br.com.box.investimentos.service;

import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.enums.PerfilRisco;

import java.math.BigDecimal;
import java.util.List;

public class PerfilRiscoCalculator {

    public int calcularPontuacao(BigDecimal volumeTotal, int quantidadeMovimentacoes,
                                 BigDecimal rentabilidadeMedia) {
        double scoreVolume = Math.min(volumeTotal.doubleValue() / 100_000.0, 1.0) * 40.0;
        double scoreFrequencia = Math.min(quantidadeMovimentacoes / 30.0, 1.0) * 30.0;
        double scoreRentabilidade = Math.min(rentabilidadeMedia.doubleValue() / 0.20, 1.0) * 30.0;

        int total = (int) Math.round(scoreVolume + scoreFrequencia + scoreRentabilidade);
        return Math.max(0, Math.min(100, total));
    }

    public BigDecimal calcularRentabilidadeMediaInvestimentos(List<Investimento> investimentos) {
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

    public BigDecimal calcularRentabilidadeMediaSimulacoes(List<Simulacao> simulacoes) {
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

    public PerfilRisco classificarPerfil(int score) {
        if (score < 40) return PerfilRisco.CONSERVADOR;
        if (score < 70) return PerfilRisco.MODERADO;
        if (score <= 100) return PerfilRisco.AGRESSIVO;
        return PerfilRisco.NAO_CLASSIFICADO;
    }
}
