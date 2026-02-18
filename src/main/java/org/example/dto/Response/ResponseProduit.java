package org.example.dto.Response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.ObjectId;
import org.example.model.Categorie;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ResponseProduit {
    private String id;
    private String libelle;
    private Double prixVente;
    private Double prixAchat;
    private Integer quantite;
    private String codeBar;
    private ResponseCategorie categorie;
}
