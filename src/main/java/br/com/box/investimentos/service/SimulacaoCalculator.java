package br.com.box.investimentos.service;

import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.math.RoundingMode;

@ApplicationScoped
public class SimulacaoCalculator {

    public BigDecimal calcularValorFinal(BigDecimal valor, BigDecimal rentabilidadeAnual, int prazoMeses) {
        BigDecimal rentabilidadeProporcional = calcularRentabilidadeProporcional(rentabilidadeAnual, prazoMeses);
        return valor.multiply(BigDecimal.ONE.add(rentabilidadeProporcional));
    }

    public BigDecimal calcularRentabilidadeProporcional(BigDecimal rentabilidadeAnual, int prazoMeses) {
        return rentabilidadeAnual
                .multiply(BigDecimal.valueOf(prazoMeses))
                .divide(BigDecimal.valueOf(12), 4, RoundingMode.HALF_UP);
    }
}
