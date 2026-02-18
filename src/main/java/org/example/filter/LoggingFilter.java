package org.example.filter;

import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.ext.Provider;
import java.io.IOException;

@Provider
public class LoggingFilter implements ContainerRequestFilter {
    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        System.out.println("Logging Filter: "+ requestContext.getUriInfo().getPath());
        System.out.println("Logging Filter methode: "+ requestContext.getMethod());
        System.out.println("Logging Filter requête: "+ requestContext.getRequest());
    }
}
