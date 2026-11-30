package br.com.box.investimentos.dto.request;

import br.com.box.investimentos.enums.TipoProduto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record SimulacaoRequest(
        @NotNull(message = "ClienteId é obrigatório")
        Long clienteId,

        @NotNull(message = "Valor é obrigatório")
        @Positive(message = "Valor deve ser maior que zero")
        BigDecimal valor,

        @NotNull(message = "Prazo em meses é obrigatório")
        @Positive(message = "Prazo deve ser maior que zero")
        Integer prazoMeses,

        @NotNull(message = "TipoProduto é obrigatório")
        TipoProduto tipoProduto
) {
}
