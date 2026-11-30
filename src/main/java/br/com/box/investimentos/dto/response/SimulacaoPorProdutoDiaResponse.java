package br.com.box.investimentos.dto.response;

import java.time.LocalDate;

public record SimulacaoPorProdutoDiaResponse(
        String produto,
        LocalDate data,
        long quantidadeSimulacoes,
        double mediaValorFinal
) {
}
