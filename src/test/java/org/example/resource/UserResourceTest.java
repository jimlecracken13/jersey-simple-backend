package org.example.resource;

import com.google.gson.Gson;
import org.example.dto.Request.LoginRequest;
import org.example.dto.Request.RequestUser;
import org.example.dto.Response.LoginResponse;
import org.example.dto.Response.UserResponse;
import org.example.model.UserModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import static org.junit.jupiter.api.Assertions.*;

public class UserResourceTest {

    private final String baseUrl = "http://localhost:8080/jersey-simple-app/webapi/";
    private final Gson gson = new Gson();

    private String email;
    private String password;

    // Créé un utilisateur unique avant chaque test
    @BeforeEach
    void setup() {

        email = "adiallo" + System.currentTimeMillis() + "@gmail.com";
        password = "password123";

        Client client = ClientBuilder.newClient();

        UserModel user = new UserModel();
        user.setEmail(email);
        user.setPassword(password);
        user.setLastname("Diallo");
        user.setFirstname("Amadou");

        String json =  gson.toJson(user);

        Response response = client.target(baseUrl + "register")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.entity(json, MediaType.APPLICATION_JSON));

        assertEquals(201, response.getStatus());

        client.close();
    }

    //
    private LoginResponse login() {

        Client client = ClientBuilder.newClient();

        LoginRequest request = new LoginRequest();
        request.setEmail(email);
        request.setPassword(password);

        String json = gson.toJson(request);

        Response response = client.target(baseUrl + "login")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.entity(json, MediaType.APPLICATION_JSON));

        assertEquals(200, response.getStatus());

        String entity = response.readEntity(String.class);
        client.close();

        return gson.fromJson(entity, LoginResponse.class);
    }

    // login
    @Test
    void faireUnLogin() {

        LoginResponse loginResponse = login();

        assertNotNull(loginResponse);
        assertNotNull(loginResponse.getUser());
        assertNotNull(loginResponse.getToken());
    }

    // lecture
    @Test
    void doitRetournerUnUtilisateur() {

        LoginResponse loginResponse = login();

        Client client = ClientBuilder.newClient();

        Response response = client.target(baseUrl + "users/" + loginResponse.getUser().getId())
                .request(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + loginResponse.getToken())
                .get();

        assertEquals(200, response.getStatus());

        UserResponse userResponse =
                gson.fromJson(response.readEntity(String.class), UserResponse.class);

        assertNotNull(userResponse);
        assertEquals(email, userResponse.getEmail());

        client.close();
    }

    // mise à jour
    @Test
    void doitMettreAJourUnUtilisateur() {

        LoginResponse loginResponse = login();

        Client client = ClientBuilder.newClient();

        RequestUser requestUser = new RequestUser();
        requestUser.setFirstname("Abdou");
        requestUser.setLastname("Ibrahim");

        String json = gson.toJson(requestUser);

        Response updateResponse = client.target(baseUrl + "users/" + loginResponse.getUser().getId())
                .request(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + loginResponse.getToken())
                .put(Entity.entity(json, MediaType.APPLICATION_JSON));

        assertEquals(200, updateResponse.getStatus());

        // Vérifier mise à jour
        Response getResponse = client.target(baseUrl + "users/" + loginResponse.getUser().getId())
                .request(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + loginResponse.getToken())
                .get();

        UserResponse userResponse =
                gson.fromJson(getResponse.readEntity(String.class), UserResponse.class);

        assertEquals("Abdou", userResponse.getFirstname());
        assertEquals("Ibrahim", userResponse.getLastname());

        client.close();
    }

    // pour avoir tous les utilisateurs
    @Test
    void doitRetournerTousLesUtilisateurs() {

        LoginResponse loginResponse = login();

        Client client = ClientBuilder.newClient();

        Response response = client.target(baseUrl + "users")
                .request(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + loginResponse.getToken())
                .get();

        assertEquals(200, response.getStatus());

        String entity = response.readEntity(String.class);
        assertNotNull(entity);

        client.close();
    }

    // delete
    @Test
    void doitEffacerUnUtilisateur() {

        LoginResponse loginResponse = login();

        Client client = ClientBuilder.newClient();

        Response deleteResponse = client.target(baseUrl + "users/" + loginResponse.getUser().getId())
                .request(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + loginResponse.getToken())
                .delete();

        assertEquals(204, deleteResponse.getStatus());

        // Vérifier suppression
        Response getResponse = client.target(baseUrl + "users/" + loginResponse.getUser().getId())
                .request(MediaType.APPLICATION_JSON)
                .header("Authorization", "Bearer " + loginResponse.getToken())
                .get();

        assertEquals(404, getResponse.getStatus());

        client.close();
    }
}
