package br.com.box.investimentos.exception.mapper;

import br.com.box.investimentos.exception.PerfilInvalidoException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class PerfilInvalidoExceptionMapper implements ExceptionMapper<PerfilInvalidoException> {

    @Override
    public Response toResponse(PerfilInvalidoException exception) {
        return Response.status(Response.Status.BAD_REQUEST)
                .entity(exception.getMessage())
                .build();
    }
}
