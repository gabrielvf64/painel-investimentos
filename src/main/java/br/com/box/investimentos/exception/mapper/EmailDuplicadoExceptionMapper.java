package br.com.box.investimentos.exception.mapper;

import br.com.box.investimentos.exception.CustomErrorMessage;
import br.com.box.investimentos.exception.EmailDuplicadoException;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class EmailDuplicadoExceptionMapper extends BaseExceptionMapper<EmailDuplicadoException>
        implements ExceptionMapper<EmailDuplicadoException> {

    public EmailDuplicadoExceptionMapper(UriInfo uriInfo, ContainerRequestContext requestContext) {
        super(uriInfo, requestContext);
    }

    @Override
    public Response toResponse(EmailDuplicadoException exception) {
        CustomErrorMessage error = buildError(Response.Status.CONFLICT, exception.getMessage());
        return Response.status(Response.Status.CONFLICT).entity(error).build();
    }
}
