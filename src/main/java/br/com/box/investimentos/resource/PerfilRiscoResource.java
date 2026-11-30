package br.com.box.investimentos.resource;

import br.com.box.investimentos.dto.response.PerfilRiscoResponse;
import br.com.box.investimentos.service.PerfilRiscoService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/perfil-risco")
@Produces(MediaType.APPLICATION_JSON)
public class PerfilRiscoResource {

    private final PerfilRiscoService perfilRiscoService;

    public PerfilRiscoResource(PerfilRiscoService perfilRiscoService) {
        this.perfilRiscoService = perfilRiscoService;
    }

    @GET
    @Path("/{clienteId}")
    public PerfilRiscoResponse avaliarPerfil(@PathParam("clienteId") Long clienteId) {
        return perfilRiscoService.avaliarPerfil(clienteId);
    }
}
