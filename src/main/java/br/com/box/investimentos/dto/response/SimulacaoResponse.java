package br.com.box.investimentos.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.Instant;

public record SimulacaoResponse(
        ProdutoValidadoResponse produtoValidado,
        ResultadoSimulacaoResponse resultadoSimulacao,

        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss'Z'", timezone = "UTC")
        Instant dataSimulacao
) {
}
