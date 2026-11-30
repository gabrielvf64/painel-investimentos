package br.com.box.investimentos.exception.mapper;

import br.com.box.investimentos.exception.CustomErrorMessage;
import br.com.box.investimentos.exception.ProdutoNaoEncontradoException;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ProdutoNaoEncontradoExceptionMapper extends BaseExceptionMapper<ProdutoNaoEncontradoException>
        implements ExceptionMapper<ProdutoNaoEncontradoException> {

    public ProdutoNaoEncontradoExceptionMapper(UriInfo uriInfo, ContainerRequestContext requestContext) {
        super(uriInfo, requestContext);
    }

    @Override
    public Response toResponse(ProdutoNaoEncontradoException exception) {
        CustomErrorMessage error = buildError(Response.Status.NOT_FOUND, exception.getMessage());
        return Response.status(Response.Status.NOT_FOUND).entity(error).build();
    }
}
