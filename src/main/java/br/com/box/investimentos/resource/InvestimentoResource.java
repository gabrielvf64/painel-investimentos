package br.com.box.investimentos.resource;

import br.com.box.investimentos.dto.request.InvestimentoRequest;
import br.com.box.investimentos.dto.response.InvestimentoResponse;
import br.com.box.investimentos.service.InvestimentoService;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;


@Path("/investimentos")
@Produces(MediaType.APPLICATION_JSON)
public class InvestimentoResource {

    private final InvestimentoService investimentoService;

    public InvestimentoResource(InvestimentoService investimentoService) {
        this.investimentoService = investimentoService;
    }

    @POST
    public Response realizarInvestimento(InvestimentoRequest request) {
        InvestimentoResponse investimentoResponse = investimentoService.realizarInvestimento(request);
        return Response.status(Response.Status.CREATED).entity(investimentoResponse).build();
    }

    @GET
    @Path("/{clienteId}")
    public List<InvestimentoResponse> listarHistoricoPorCliente(@PathParam("clienteId") Long clienteId) {
        return investimentoService.listarHistoricoPorCliente(clienteId);
    }
}
