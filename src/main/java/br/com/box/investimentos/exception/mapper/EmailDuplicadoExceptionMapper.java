package br.com.box.investimentos.exception.mapper;

import br.com.box.investimentos.exception.EmailDuplicadoException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class EmailDuplicadoExceptionMapper implements ExceptionMapper<EmailDuplicadoException> {

    @Override
    public Response toResponse(EmailDuplicadoException exception) {
        return Response.status(Response.Status.CONFLICT)
                .entity(exception.getMessage())
                .build();
    }
}
