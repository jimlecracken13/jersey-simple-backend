package org.example.resource;

import java.util.Map;

import javax.inject.Inject;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;
import javax.ws.rs.core.UriInfo;

import org.example.model.UserModel;
import org.example.security.UserPrincipal;
import org.example.service.UserService;
import org.example.utilities.JwtUtil;

@Path("refresh")
@Produces(MediaType.APPLICATION_JSON)
public class RefreshToken {
    @Context SecurityContext securityContext;
    private final JwtUtil jwtUtil;
    private final UserService userService;
    @Inject
    public RefreshToken(UserService userService, JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }
    @POST
    public Response refreshToken(@Context HttpHeaders headers, @Context UriInfo uriInfo) {
        //verifier que header contient l'authorization
        String authorization = headers.getHeaderString("Authorization");
        if (authorization == null || !authorization.startsWith("Bearer ")) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Token manquant ou format invalide")
                    .build();
        }
        //recupérer l'ancien token
        String token = authorization.substring(7);
        try{
        	System.out.println("ancien token " + token);
            //recupérer l'email
            String email  = jwtUtil.getSubjectEmail(token);
            //verifier l'email avec le user actuel
            if(email==null){
                return Response.status(
                                Response.Status.UNAUTHORIZED
                        ).entity("Identité non confirmé")
                        .build();
            }
            //verifier si l'utilisateur existe dans la base donnée
            UserModel userModel = userService.getUserByEmail(email);
            if(userModel == null) {
                return Response.status(
                        Response.Status.UNAUTHORIZED
                ).entity("Token manquant ou invalide")
                        .build();
            }
            //créer un nouveau userPrincipal
            UserPrincipal principal =  new UserPrincipal(email);
            //generer le nouveau token
            String newToken = jwtUtil.generateToken(principal);
            System.out.println("Nouveau token");
            //mettre le token dans la reponse et envoyé
            return Response.ok(Map.of("token", newToken)).build();
        }catch(Exception e){
            return Response.status(
                    Response.Status.UNAUTHORIZED
            ).entity("Impossible de rafraichir le token" + e.getMessage()).build();
        }

    }
}
