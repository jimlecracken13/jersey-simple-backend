package org.example.service;

import java.util.List;

import javax.inject.Inject;
import javax.inject.Singleton;

import org.bson.types.ObjectId;
import org.example.dto.Request.RequestUser;
import org.example.model.UserModel;
import org.example.repositorie.UserRepositorie;


@Singleton
public class UserService {
    /**
     * service for simple crud
     *
     * @return
     */

    //injecter le repositorie
    private final UserRepositorie userRepositorie;
	@Inject
    public UserService(UserRepositorie userRepositorie) {
        this.userRepositorie = userRepositorie;
    }

    public UserModel addUser(UserModel user){
        //verifier si l'email n'existe pas
        return userRepositorie.addUser(user);
    }

    public boolean deleteUser(ObjectId id){
        return userRepositorie.deleteUser(id);
    }
    public RequestUser updateUser(ObjectId id, RequestUser user){
        return userRepositorie.updateUser(id, user);
        }
    public List<UserModel> getAllUsers(){
        return  userRepositorie.getAllUsers();
    }

    public UserModel getUserById(ObjectId id){
        return userRepositorie.getUserById(id);
    }
    
    public UserModel getUserByEmail(String email) {
        return userRepositorie.getUserByEmail(email);
    }
    

}
