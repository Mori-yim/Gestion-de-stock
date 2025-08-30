package com.example.gestionDeStock.entity;

import jakarta.persistence.Entity;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class Client extends User {
    private String telephone;
    private String adresse;
}
