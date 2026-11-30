package br.com.box.investimentos.dto.response;

import java.util.List;

public record TelemetriaResponse(
        List<ServicosResponse> servicos,
        PeriodoResponse periodo
) {
}
