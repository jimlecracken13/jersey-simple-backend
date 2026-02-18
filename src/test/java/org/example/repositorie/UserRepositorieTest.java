package org.example.repositorie;

import com.mongodb.client.FindIterable;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import org.example.db.MongodbManager;
import org.example.dto.Request.RequestUser;
import org.example.model.UserModel;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.runner.Request;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.Assertions;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserRepositorieTest {

    //creer mock du manager de la base de données
    @Mock
    MongodbManager mongodbManager;

    //creer mock pour database
    @Mock
    MongoDatabase mongoDatabase;

    //creer mock pour les collections
    @Mock
    MongoCollection<UserModel> collection;

    @Mock
    FindIterable<UserModel> findIterable;

    @Mock
            DeleteResult deleteResult;

    @Mock
            UpdateResult result;

    //les injecter dans la classe
    UserRepositorie userRepositorie;

    //avant chaque test
    @BeforeEach
    public void setup(){
        when(mongodbManager.getDatabase()).thenReturn(mongoDatabase);
        when(mongoDatabase.getCollection("users", UserModel.class)).thenReturn(collection);
        //instancier le repo
        userRepositorie =  new UserRepositorie(mongodbManager);
    }

    @Test
    void doitAjouterUserSiEmailNexistePas(){
        //Arrange
        UserModel user = new UserModel();
        user.setEmail("jimlecracken13@gmail.com");
        when(collection.find(any(Bson.class))).thenReturn(findIterable);
        when(findIterable.first()).thenReturn(null);

        // Act
        UserModel result = userRepositorie.addUser(user);

        // Assert
        Assertions.assertNotNull(result);
        verify(collection, times(1)).insertOne(user);

    }
    @Test
    void neDoitPasAjouterUserSiEmailNexistePas(){
        //Arrange
        UserModel user = new UserModel();
        user.setEmail("jimlecracken13@gmail.com");
        when(collection.find(any(Bson.class))).thenReturn(findIterable);
        when(findIterable.first()).thenReturn(new UserModel());

        //Act
        UserModel result = userRepositorie.addUser(user);

        // Assert
        Assertions.assertNull(result);
        verify(collection, never()).insertOne(any());
    }
    @Test
    void doitSupprimerUnUtilisateurDejaPresent(){
        //Arrange
        UserModel user = new UserModel();
        ObjectId id  = new ObjectId();
        when(collection.deleteOne(any(Bson.class))).thenReturn(deleteResult);
        when(deleteResult.getDeletedCount()).thenReturn(1L);

        //Act
        boolean aBoolean = userRepositorie.deleteUser(id);

        //Assert
        Assertions.assertTrue(aBoolean);
        verify(collection, times(1)).deleteOne(any(Bson.class));
    }

    @Test
    void neDoitPasSupprimerUnUtilisateurNonPresent(){
        UserModel user = new UserModel();
        ObjectId id  = new ObjectId();
        when(collection.deleteOne(any(Bson.class))).thenReturn(deleteResult);
        when(deleteResult.getDeletedCount()).thenReturn(0L);

        //Act
        boolean aBoolean = userRepositorie.deleteUser(id);

        //Assert
        Assertions.assertFalse(aBoolean);
        verify(collection, times(1)).deleteOne(any(Bson.class));
    }

    @Test
    void mettreAJourSiUtilisateurDejaPresent(){
        RequestUser user = new RequestUser();
        ObjectId id  = new ObjectId();
        when(collection.find(any(Bson.class))).thenReturn(findIterable);
        when(findIterable.first()).thenReturn(new UserModel());
        when(collection.updateOne(any(Bson.class), any(Bson.class))).thenReturn(result);
        when(result.getMatchedCount()).thenReturn(1L);

        //Act
        RequestUser userUpdated = userRepositorie.updateUser(id,user);

        Assertions.assertNotNull(userUpdated);
        verify(collection, times(1)).updateOne(any(Bson.class), any(Bson.class));
    }

    @Test
    void nePasMettreUnUtilisateurQuiNexistePas(){
        RequestUser user = new RequestUser();
        ObjectId id  = new ObjectId();

        when(collection.find(any(Bson.class))).thenReturn(findIterable);
        when(findIterable.first()).thenReturn(null);


        //Act
        RequestUser userUpdate = userRepositorie.updateUser(id,user);

        //Assert
        Assertions.assertNull(userUpdate);
        verify(collection, never()).updateOne(any(Bson.class), any(Bson.class));
    }
}
