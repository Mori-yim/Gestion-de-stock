package com.example.gestionDeStock.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class Fournisseur {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String nom;
    private String entreprise;
    private String contact;
    private String adresse;

    @OneToMany(mappedBy = "fournisseur")
    private List<Produit> produits;
}
