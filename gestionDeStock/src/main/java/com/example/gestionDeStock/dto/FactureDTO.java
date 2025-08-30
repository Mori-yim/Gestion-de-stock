package com.example.gestionDeStock.dto;

import lombok.*;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class FactureDTO {
    private Long id;
    private LocalDate dateFacture;
    private double montantTotal;
    private Long commandeId;
}
