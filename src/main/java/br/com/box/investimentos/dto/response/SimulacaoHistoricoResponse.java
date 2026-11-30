package br.com.box.investimentos.dto.response;

import java.math.BigDecimal;

public record SimulacaoHistoricoResponse(
        Long id,
        Long clienteId,
        String produto,
        BigDecimal valorInvestido,
        BigDecimal valorFinal,
        Integer prazoMeses,
        String dataSimulacao
) {
}
