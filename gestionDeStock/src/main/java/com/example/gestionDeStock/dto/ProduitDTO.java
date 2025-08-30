package com.example.gestionDeStock.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ProduitDTO {
    private Long id;
    private String nom;
    private double prix;
    private int quantite;
    private Long categorieId;
    private Long fournisseurId;
}
