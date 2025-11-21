package br.com.box.investimentos.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SimulacaoCalculatorTest {

    private final SimulacaoCalculator calculator = new SimulacaoCalculator();


    @Test
    void deveCalcularRentabilidadeProporcionalCorretamente() {
        BigDecimal proporcional = calculator.calcularRentabilidadeProporcional(BigDecimal.valueOf(0.12), 6);

        assertEquals(BigDecimal.valueOf(0.06).setScale(2), proporcional);
    }

    @Test
    void deveCalcularRentabilidadeProporcionalComPrazoZero() {
        BigDecimal proporcional = calculator.calcularRentabilidadeProporcional(BigDecimal.valueOf(0.12), 0);

        assertEquals(BigDecimal.ZERO.setScale(2), proporcional);
    }

    @Test
    void deveCalcularValorFinalCorretamente() {
        BigDecimal valorFinal = calculator.calcularValorFinal(BigDecimal.valueOf(1000), BigDecimal.valueOf(0.12), 12);

        assertEquals(BigDecimal.valueOf(1120.00).setScale(2), valorFinal);
    }

    @Test
    void deveCalcularValorFinalComPrazoZero() {
        BigDecimal valorFinal = calculator.calcularValorFinal(BigDecimal.valueOf(1000), BigDecimal.valueOf(0.12), 0);

        assertEquals(BigDecimal.valueOf(1000.00).setScale(2), valorFinal);
    }

    @Test
    void deveCalcularValorFinalComRentabilidadeZero() {
        BigDecimal valorFinal = calculator.calcularValorFinal(BigDecimal.valueOf(1000), BigDecimal.ZERO, 12);

        assertEquals(BigDecimal.valueOf(1000.00).setScale(2), valorFinal);
    }
}
