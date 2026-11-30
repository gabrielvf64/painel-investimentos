package br.com.box.investimentos.dto.response;

import java.math.BigDecimal;

public record ResultadoSimulacaoResponse(
        BigDecimal valorFinal,
        BigDecimal rentabilidadeEfetiva,
        Integer prazoMeses
) {
}
