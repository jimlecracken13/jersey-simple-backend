package org.example.resource;

import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.example.dto.Request.LoginRequest;
import org.example.dto.Response.LoginResponse;
import org.example.model.UserModel;
import org.example.security.UserPrincipal;
import org.example.service.AuthentificationService;
import org.example.utilities.JwtUtil;

@Path("/login")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class Authentification {

    private final JwtUtil jwtUtil = new JwtUtil();
    @Inject
   AuthentificationService authentificationService;

    @POST
    public Response getToken(LoginRequest loginRequest) {

        
        if(loginRequest == null) {
        	return Response.status(
        			Response.Status.BAD_REQUEST
        			).entity("Request invalide")
        			.build();
        }
        
       

        //retourner l'utilisatuer authentifié
        UserModel userModel = authentificationService.getUser(loginRequest);
        

        //verifié si le user authentifié n'est pas null ou pas
        if(userModel == null) {
            return Response.status(
                    Response.Status.NOT_FOUND
            ).entity("Email ou mot de passe invalide").build();
        }
        
        //créer le user Principale
        UserPrincipal userPrincipal = new UserPrincipal(userModel.getEmail());

        //génerer le token
        String token = jwtUtil.generateToken(userPrincipal);

        if(token == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Echec de l'authentification").build();
        }

        //retourner le token et le userResponse
        /**
         * Cette méthode est appliqué ici car le UserResponse n'a pas beaucoup de champs,
         * la bonne méthode est de faire deux requêtes, pour le token et pour le current user
         */
        System.out.print("Juste avant la response " + userModel.getEmail());
        LoginResponse loginResponse = new LoginResponse(token, userModel.toResponse());
        return Response.ok(loginResponse).build();
    }
    

}
