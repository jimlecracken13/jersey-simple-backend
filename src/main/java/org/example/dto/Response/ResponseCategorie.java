package org.example.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.example.model.Produit;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ResponseCategorie {
    private String id;
    private String libelle;

}
