package br.com.box.investimentos.dto.response;

public record SimulacaoResponse(
        ProdutoResponse produtoValidado,
        ResultadoSimulacaoResponse resultadoSimulacao,
        String dataSimulacao
) {
}
