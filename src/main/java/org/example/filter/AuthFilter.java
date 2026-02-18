package org.example.filter;

import org.example.binding.Secured;
import org.example.security.AppSecurityContext;
import org.example.security.UserPrincipal;
import org.example.utilities.JwtUtil;

import javax.annotation.Priority;
import javax.ws.rs.Priorities;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.ext.Provider;
import java.io.IOException;


@Provider
@Secured
public class AuthFilter implements ContainerRequestFilter {

    JwtUtil jwtUtil= new JwtUtil();

    @Override
    public void filter(ContainerRequestContext requestContext) throws IOException {
        //recuperer le header
        String authorization = requestContext.getHeaderString(HttpHeaders.AUTHORIZATION);

        //verifier si le header est present
        if(authorization == null || !authorization.startsWith("Bearer ")) {
            //lever une exception
            requestContext.abortWith(
                    Response.status(
                            Response.Status.UNAUTHORIZED.getStatusCode()
                    ).entity("Token absent ou invalide").build()
            );
            return;
            
        }
        //recuperer le token
        String token = authorization.substring(7);
        System.out.println("Filter authentification");

        //verifier si le token est valide ou non expiré
        if(!jwtUtil.isValid(token) || jwtUtil.isExpired(token)) {
            requestContext.abortWith(
                    Response.status(
                            Response.Status.UNAUTHORIZED.getStatusCode()
                    ).entity("Token absent ou invalide").build()
            );
            return;
        }

        //recuperer l'email
        String email = jwtUtil.getSubjectEmail(token);
       

        //creer encore un UserPrincipal
        UserPrincipal userPrincipal = new UserPrincipal(email);

        //passer le user principal à la sécurité contexte
        SecurityContext securityContext = new AppSecurityContext(userPrincipal);

        //passer le securité contexte à la requestContext
        requestContext.setSecurityContext(securityContext);

    }
}
