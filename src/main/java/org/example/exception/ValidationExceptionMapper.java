package org.example.exception;

import javax.validation.ConstraintViolationException;
import javax.validation.ValidationException;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class ValidationExceptionMapper implements ExceptionMapper<ConstraintViolationException> {

    @Override
    public Response toResponse(ConstraintViolationException e) {
        return Response.status(
                Response.Status.NOT_FOUND
        ).entity(
                e.getConstraintViolations()
                        .stream()
                        .map(v -> v.getPropertyPath() + " "+
                                v.getMessage()).toArray()
        ).build();
    }
}
