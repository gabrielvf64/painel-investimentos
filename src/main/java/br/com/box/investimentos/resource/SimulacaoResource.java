package br.com.box.investimentos.resource;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.dto.response.SimulacaoHistoricoResponse;
import br.com.box.investimentos.dto.response.SimulacaoPorProdutoDiaResponse;
import br.com.box.investimentos.service.SimulacaoService;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/simulacoes")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SimulacaoResource {

    private final SimulacaoService service;

    public SimulacaoResource(SimulacaoService service) {
        this.service = service;
    }

    @POST
    @Path("/simular-investimento")
    public Response simular(@Valid SimulacaoRequest request) {
        return Response.status(Response.Status.CREATED)
                .entity(service.simular(request))
                .build();
    }

    @GET
    public List<SimulacaoHistoricoResponse> listarTodas() {
        return service.listarTodas();
    }

    @GET
    @Path("/por-produto-dia")
    public List<SimulacaoPorProdutoDiaResponse> listarPorProdutoDia(
            @QueryParam("dataInicio") String dataInicio,
            @QueryParam("dataFim") String dataFim,
            @QueryParam("produto") String produto
    ) {
        return service.listarPorProdutoDia(dataInicio, dataFim, produto);
    }
}
