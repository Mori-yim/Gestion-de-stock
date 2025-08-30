package com.example.gestionDeStock.dto;

import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CommandeDTO {
    private Long id;
    private LocalDate dateCommande;
    private Long clientId;
    private List<Long> produitsIds;
}
