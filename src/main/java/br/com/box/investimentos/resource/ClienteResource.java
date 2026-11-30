package br.com.box.investimentos.resource;

import br.com.box.investimentos.dto.request.ClienteRequest;
import br.com.box.investimentos.dto.response.ClienteResponse;
import br.com.box.investimentos.service.ClienteService;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/clientes")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ClienteResource {

    private final ClienteService clienteService;

    public ClienteResource(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @POST
    public Response cadastrar(@Valid ClienteRequest request) {
        ClienteResponse clienteResponse = clienteService.cadastrar(request);
        return Response.status(Response.Status.CREATED).entity(clienteResponse).build();
    }
}
