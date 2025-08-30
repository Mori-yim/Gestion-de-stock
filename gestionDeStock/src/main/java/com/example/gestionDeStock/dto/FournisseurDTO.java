package com.example.gestionDeStock.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class FournisseurDTO {
    private Long id;
    private String nom;
    private String entreprise;
    private String contact;
    private String adresse;
}
