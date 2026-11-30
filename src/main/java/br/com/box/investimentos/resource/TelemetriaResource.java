package br.com.box.investimentos.resource;

import br.com.box.investimentos.dto.response.TelemetriaResponse;
import br.com.box.investimentos.service.TelemetriaService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;

import java.time.LocalDate;

@Path("/telemetria")
@Produces(MediaType.APPLICATION_JSON)
public class TelemetriaResource {

    private final TelemetriaService telemetriaService;

    public TelemetriaResource(TelemetriaService telemetriaService) {
        this.telemetriaService = telemetriaService;
    }

    @GET
    public TelemetriaResponse obterTelemetria(@QueryParam("inicio") String inicio,
                                              @QueryParam("fim") String fim) {
        LocalDate dataInicio = LocalDate.parse(inicio);
        LocalDate dataFim = LocalDate.parse(fim);
        return telemetriaService.obterTelemetria(dataInicio, dataFim);
    }
}
