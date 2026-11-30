package br.com.box.investimentos.dto.response;

import java.math.BigDecimal;

public record InvestimentoResponse(
        Long id,
        String tipo,
        BigDecimal valor,
        BigDecimal rentabilidade,
        String data
) {
}
