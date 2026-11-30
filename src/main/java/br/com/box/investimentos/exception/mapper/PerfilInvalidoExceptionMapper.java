package br.com.box.investimentos.exception.mapper;

import br.com.box.investimentos.exception.CustomErrorMessage;
import br.com.box.investimentos.exception.PerfilInvalidoException;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class PerfilInvalidoExceptionMapper extends BaseExceptionMapper<PerfilInvalidoException>
        implements ExceptionMapper<PerfilInvalidoException> {

    public PerfilInvalidoExceptionMapper(UriInfo uriInfo, ContainerRequestContext requestContext) {
        super(uriInfo, requestContext);
    }

    @Override
    public Response toResponse(PerfilInvalidoException exception) {
        CustomErrorMessage error = buildError(Response.Status.BAD_REQUEST, exception.getMessage());
        return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
    }
}
