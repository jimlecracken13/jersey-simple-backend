package org.example.repositorie;


import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.types.ObjectId;
import org.example.db.MongodbManager;
import org.example.dto.Request.RequestUser;
import org.example.model.UserModel;
import org.example.security.UserPrincipal;

import javax.inject.Inject;
import javax.inject.Singleton;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.SecurityContext;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.combine;
import static com.mongodb.client.model.Updates.set;

@Singleton
public class UserRepositorie {
    //accès à la base de données
    private final MongoCollection<UserModel> userCollection;
    private final MongodbManager mongodbManager;

    @Inject
    public UserRepositorie(MongodbManager mongodbManager) {
        this.mongodbManager = mongodbManager;
        this.userCollection = mongodbManager.getDatabase().getCollection("users", UserModel.class);
    }

    public UserModel addUser(UserModel user){
        //verifier si l'email n'existe pas
        UserModel existingUserByEmail = userCollection
                .find(eq("email", user.getEmail()))
                .first();

        if(existingUserByEmail != null){
            return null; //veut dire qu'un utilisateur avec cet email existe déjà
        }

        //ajouter
        userCollection.insertOne(user);
        return user;
    }

    public boolean deleteUser(ObjectId id){
        DeleteResult deleteResult = userCollection.deleteOne(eq("_id", id));
        return deleteResult.getDeletedCount() == 1;
    }
    public RequestUser updateUser(ObjectId id, RequestUser user){

        //verifier que l'utilisateur existe
        UserModel existingUser = userCollection
                .find(eq("_id", id))
                .first();
        if (existingUser == null) {
            return null; // l'utilisateur n'existe pas
        }
        UpdateResult result = userCollection.updateOne(
                eq("_id", id),
                combine(
                        set("lastname", user.getLastname() == null ?
                                existingUser.getLastname() : user.getLastname()),
                        set("firstname", user.getFirstname() == null ?
                                existingUser.getFirstname() : user.getFirstname()),
                        set("email", user.getEmail() == null ?
                                existingUser.getEmail() : user.getEmail())
                )
        );

        if (result.getMatchedCount() == 0) {
            return null; // aucun user trouvé
        }

        return user;
    }
    public List<UserModel> getAllUsers(){
        return userCollection.find().into(new ArrayList<>());
    }



    public UserModel getUserById(ObjectId id){
        return userCollection.find(eq("_id", id)).first();
    }

    public UserModel getUserByEmail(String email) {
        return userCollection.find(eq("email",email)).first();

    }

    public UserModel getMe(@Context SecurityContext securityContext)
    {
        UserPrincipal user =
                (UserPrincipal) securityContext.getUserPrincipal();
        if(user == null) {
            //lever une exception??
        }
        //on crée le userResponse
        return getUserByEmail(user.getName());
    }

}
