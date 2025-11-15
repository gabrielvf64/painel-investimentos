package br.com.box.investimentos.service;

import jakarta.enterprise.context.ApplicationScoped;

import java.math.BigDecimal;
import java.math.RoundingMode;

@ApplicationScoped
public class SimulacaoCalculator {

    public BigDecimal calcularValorFinal(BigDecimal valor, BigDecimal rentabilidadeAnual, int prazoMeses) {
        BigDecimal rentabilidadeProporcional = calcularRentabilidadeProporcional(rentabilidadeAnual, prazoMeses);
        BigDecimal resultado = valor.multiply(BigDecimal.ONE.add(rentabilidadeProporcional));
        return resultado.setScale(2, RoundingMode.HALF_UP);
    }

    public BigDecimal calcularRentabilidadeProporcional(BigDecimal rentabilidadeAnual, int prazoMeses) {
        BigDecimal proporcional = rentabilidadeAnual
                .multiply(BigDecimal.valueOf(prazoMeses))
                .divide(BigDecimal.valueOf(12), 4, RoundingMode.HALF_UP);
        return proporcional.setScale(2, RoundingMode.HALF_UP);
    }
}
