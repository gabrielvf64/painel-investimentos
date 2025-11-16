package br.com.box.investimentos.dto.request;

import java.math.BigDecimal;

public record InvestimentoRequest(
        Long clienteId,
        Long produtoId,
        BigDecimal valor,
        String data
) {
}
