package br.com.box.investimentos.resource;

import br.com.box.investimentos.dto.request.SimulacaoRequest;
import br.com.box.investimentos.service.SimulacaoService;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/simular-investimento")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class SimulacaoResource {

    private final SimulacaoService service;

    public SimulacaoResource(SimulacaoService service) {
        this.service = service;
    }

    @POST
    public Response criar(@Valid SimulacaoRequest request) {
        return Response.status(Response.Status.CREATED)
                .entity(service.criar(request))
                .build();
    }
}
