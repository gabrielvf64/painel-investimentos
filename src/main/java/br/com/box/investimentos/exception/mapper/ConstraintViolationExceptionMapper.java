package br.com.box.investimentos.exception.mapper;

import br.com.box.investimentos.exception.CustomErrorMessage;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

import java.util.HashMap;
import java.util.Map;

@Provider
public class ConstraintViolationExceptionMapper extends BaseExceptionMapper<ConstraintViolationException>
        implements ExceptionMapper<ConstraintViolationException> {

    public ConstraintViolationExceptionMapper(UriInfo uriInfo, ContainerRequestContext requestContext) {
        super(uriInfo, requestContext);
    }

    @Override
    public Response toResponse(ConstraintViolationException exception) {
        Map<String, String> fieldErrors = new HashMap<>();
        for (ConstraintViolation<?> violation : exception.getConstraintViolations()) {
            String field = violation.getPropertyPath().toString();
            if (field.contains(".")) {
                field = field.substring(field.lastIndexOf('.') + 1);
            }
            fieldErrors.put(field, violation.getMessage());
        }

        CustomErrorMessage error = buildError(Response.Status.BAD_REQUEST, "Erro de validação", fieldErrors);
        return Response.status(Response.Status.BAD_REQUEST).entity(error).build();
    }
}
