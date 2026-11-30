package br.com.box.investimentos.exception.mapper;

import br.com.box.investimentos.exception.ClienteNaoEncontradoException;
import br.com.box.investimentos.exception.CustomErrorMessage;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ClienteNaoEncontradoExceptionMapper extends BaseExceptionMapper<ClienteNaoEncontradoException>
        implements ExceptionMapper<ClienteNaoEncontradoException> {

    public ClienteNaoEncontradoExceptionMapper(UriInfo uriInfo, ContainerRequestContext requestContext) {
        super(uriInfo, requestContext);
    }

    @Override
    public Response toResponse(ClienteNaoEncontradoException exception) {
        CustomErrorMessage error = buildError(Response.Status.NOT_FOUND, exception.getMessage());
        return Response.status(Response.Status.NOT_FOUND).entity(error).build();
    }
}
