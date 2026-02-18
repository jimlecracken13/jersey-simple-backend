package org.example.model;

import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;
import org.example.dto.Request.ProduitRequest;
import org.example.dto.Response.ResponseCategorie;
import org.example.dto.Response.ResponseProduit;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Produit {
    @BsonId
    @BsonProperty("_id")
    private ObjectId id;
    @NotBlank
    private String libelle;
    @NotBlank
    private Double prixVente;
    @NotBlank
    private Double prixAchat;
    @NotNull(message = "Donnez la quantité")
    private Integer quantite;
    @NotBlank
    private String codeBar;
    //id de la categorie
    private Categorie categorie;


    public ResponseProduit toResponse(){
        return new ResponseProduit(
                this.id.toHexString(),
                this.libelle,
                this.prixVente,
                this.prixAchat,
                this.quantite,
                this.codeBar,
                this.categorie.toResponse()
        );
    }

    public Produit toProduit(ProduitRequest responseProduit){
        Produit produit = new Produit();
        //produit.setId(new ObjectId(responseProduit.getId()));
        produit.setLibelle(responseProduit.getLibelle());
        produit.setPrixVente(responseProduit.getPrixVente());
        produit.setPrixAchat(responseProduit.getPrixAchat());
        produit.setQuantite(responseProduit.getQuantite());
        produit.setCodeBar(responseProduit.getCodeBar());
        return produit;
    }
}
