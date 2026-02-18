package org.example.dto.Request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ProduitRequest {
    private String libelle;
    private Double prixVente;
    private Double prixAchat;
    private Integer quantite;
    private String codeBar;
    private String idCategorie;
}
