package br.com.box.investimentos.service;

import br.com.box.investimentos.entity.Investimento;
import br.com.box.investimentos.entity.Simulacao;
import br.com.box.investimentos.enums.PerfilRisco;
import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@ApplicationScoped
public class PerfilRiscoCalculator {

    private static final double PESO_VOLUME = 35.0;
    private static final double PESO_FREQUENCIA = 25.0;
    private static final double PESO_RENTABILIDADE = 25.0;
    private static final double PESO_LIQUIDEZ = 15.0;

    public int calcularPontuacao(BigDecimal volumeTotal,
                                 int quantidadeMovimentacoes,
                                 BigDecimal rentabilidadeMedia,
                                 boolean prefereLiquidez) {

        Objects.requireNonNull(volumeTotal, "Volume total não pode ser nulo");
        Objects.requireNonNull(rentabilidadeMedia, "Rentabilidade média não pode ser nula");

        double scoreVolume = Math.min(volumeTotal.doubleValue() / 100_000.0, 1.0) * PESO_VOLUME;
        double scoreFrequencia = Math.min(quantidadeMovimentacoes / 30.0, 1.0) * PESO_FREQUENCIA;
        double scoreRentabilidade = Math.min(rentabilidadeMedia.doubleValue() / 0.20, 1.0) * PESO_RENTABILIDADE;
        double scoreLiquidez = prefereLiquidez ? PESO_LIQUIDEZ : 0.0;

        int total = (int) Math.round(scoreVolume + scoreFrequencia + scoreRentabilidade + scoreLiquidez);

        return Math.max(0, Math.min(100, total));
    }

    public BigDecimal calcularRentabilidadeMediaInvestimentos(List<Investimento> investimentos) {
        List<BigDecimal> valores = investimentos.stream()
                .filter(inv -> inv.getProduto() != null && inv.getProduto().getRentabilidade() != null)
                .map(inv -> inv.getProduto().getRentabilidade())
                .collect(Collectors.toList());

        return calcularMedia(valores);
    }

    public BigDecimal calcularRentabilidadeMediaSimulacoes(List<Simulacao> simulacoes) {
        List<BigDecimal> valores = simulacoes.stream()
                .filter(sim -> sim.getProduto() != null && sim.getProduto().getRentabilidade() != null)
                .map(sim -> sim.getProduto().getRentabilidade())
                .collect(Collectors.toList());

        return calcularMedia(valores);
    }

    public PerfilRisco classificarPerfil(int score) {
        if (score < 40) return PerfilRisco.CONSERVADOR;
        if (score < 70) return PerfilRisco.MODERADO;
        if (score <= 100) return PerfilRisco.AGRESSIVO;
        return PerfilRisco.NAO_CLASSIFICADO;
    }

    private BigDecimal calcularMedia(List<BigDecimal> valores) {
        if (valores.isEmpty()) return BigDecimal.ZERO;

        BigDecimal soma = valores.stream()
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return soma.divide(BigDecimal.valueOf(valores.size()), RoundingMode.HALF_UP);
    }
}
