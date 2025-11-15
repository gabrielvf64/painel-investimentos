package br.com.box.investimentos.dto.request;

import br.com.box.investimentos.enums.TipoProduto;

import java.math.BigDecimal;

public record SimulacaoRequest(
        Long clienteId,
        BigDecimal valor,
        Integer prazoMeses,
        TipoProduto tipoProduto
) {
}
