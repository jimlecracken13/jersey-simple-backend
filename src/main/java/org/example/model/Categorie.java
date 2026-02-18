package org.example.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;
import org.example.dto.Response.ResponseCategorie;

import javax.validation.constraints.NotBlank;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Categorie {
    @BsonId
    @BsonProperty("_id")
    private ObjectId id;
    @NotBlank(message = "Donnez le nom")
    private String libelle;

    public ResponseCategorie toResponse(){
        return new ResponseCategorie(
          this.id.toHexString(),
          this.libelle
        );
    }

}
