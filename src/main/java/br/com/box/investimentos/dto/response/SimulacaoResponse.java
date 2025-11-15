package br.com.box.investimentos.dto.response;

public record SimulacaoResponse(
        ProdutoValidadoResponse produtoValidado,
        ResultadoSimulacaoResponse resultadoSimulacao,
        String dataSimulacao
) {
}
