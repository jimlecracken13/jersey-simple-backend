package org.example.utilities;

import org.bson.Document;
import org.example.model.UserModel;

public class MapperTo {
    public UserModel toUserModel(Document document){
        return new UserModel(
                document.getObjectId("_id"),
                document.getString("firstname"),
                document.getString("lastname"),
                document.getString("email"),
                document.getString("password"));
    }

}
