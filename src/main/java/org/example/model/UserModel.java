package org.example.model;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;
import org.example.dto.Response.UserResponse;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class UserModel {
    //modifier pour que l'id soit générer automatiquement

    @BsonId
    @BsonProperty("_id")
    private ObjectId id;
    @NotBlank
    private String firstname;
    @NotBlank
    private String lastname;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Size(min = 1, max = 20)
    private String password;

    public UserResponse toResponse() {
        return new UserResponse(
        		this.id.toHexString(),
                this.firstname,
                this.lastname,
                this.email
        );
    }
}
