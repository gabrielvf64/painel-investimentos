package br.com.box.investimentos.resource;

import br.com.box.investimentos.dto.response.ProdutoValidadoResponse;
import br.com.box.investimentos.service.ProdutoService;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

import java.util.List;

@Path("/produtos-recomendados")
@Produces(MediaType.APPLICATION_JSON)
public class ProdutoResource {

    private final ProdutoService produtoService;

    public ProdutoResource(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GET
    @Path("/{perfil}")
    public List<ProdutoValidadoResponse> getProdutosRecomendados(@PathParam("perfil") String perfil) {
        return produtoService.recomendarPorPerfil(perfil);
    }
}
