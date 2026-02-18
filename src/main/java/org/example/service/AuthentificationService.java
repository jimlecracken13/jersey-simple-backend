package org.example.service;

import static com.mongodb.client.model.Filters.eq;

import org.bson.Document;
import org.example.db.MongodbManager;
import org.example.dto.Request.LoginRequest;
import org.example.model.UserModel;
import org.example.utilities.MapperTo;

import com.google.gson.Gson;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import org.glassfish.jersey.process.internal.RequestScoped;

import javax.inject.Inject;

@RequestScoped
public class AuthentificationService {

    private final MongoCollection<Document> userCollection;
    MapperTo mapper = new MapperTo();
    private final MongodbManager mongodbManager;

    @Inject
    public AuthentificationService(MongodbManager mongodbManager) {
        this.mongodbManager = mongodbManager;
        // Maintenant mongodbManager n'est plus null !
        this.userCollection = mongodbManager.getDatabase().getCollection("users");
    }
    //return le token
    public UserModel getUser(LoginRequest loginRequest) {

        //verifier si l'utilisateur existe dans la base de données
        Document doc = userCollection.find(
        		Filters.and(
        				eq("email", loginRequest.getEmail()),
        				eq("password",loginRequest.getPassword())
        				)
        		).first();
        
        if(doc == null) {
        	System.out.println("Aucun utilisateur trouvé pour email : " + loginRequest.getEmail());
            return null;
        }
        //convertir doc en class
        UserModel userModel = mapper.toUserModel(doc);
        System.out.println("id " + userModel.getId());


        //authentification reussis
        //tranformer en User principal
        return userModel;

    }


}
