package com.example.gestionDeStock.entity;

import jakarta.persistence.Entity;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class Admin extends User {
   private String code;
}
