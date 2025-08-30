/*
 * FournisseurService.java
 * Service for managing Fournisseur entities.
 *
 * Explanations:
 * - save(dto): builds a Fournisseur entity from DTO and saves it.
 * - findAll(): retrieves all fournisseurs and converts them to DTOs for API responses.
 * - delete(id): deletes the entity by id.
 *
 * Note: For production, add validations and better exception handling (ResourceNotFoundException).
 */

package com.example.gestionDeStock.service;

//import com.gestionstock.dto.FournisseurDTO;
//import com.gestionstock.entity.Fournisseur;
//import com.gestionstock.repository.FournisseurRepository;
import com.example.gestionDeStock.dto.FournisseurDTO;
import com.example.gestionDeStock.entity.Fournisseur;
import com.example.gestionDeStock.repository.FournisseurRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FournisseurService {
    private final FournisseurRepository repo;
    public FournisseurService(FournisseurRepository repo) { this.repo = repo; }

    public FournisseurDTO save(FournisseurDTO dto) {
        Fournisseur f = new Fournisseur();
        f.setId(dto.getId()); f.setNom(dto.getNom()); f.setEntreprise(dto.getEntreprise());
        f.setContact(dto.getContact()); f.setAdresse(dto.getAdresse());
        Fournisseur saved = repo.save(f);
        dto.setId(saved.getId());
        return dto;
    }

    public List<FournisseurDTO> findAll() {
        return repo.findAll().stream().map(f -> {
            FournisseurDTO d = new FournisseurDTO();
            d.setId(f.getId()); d.setNom(f.getNom()); d.setEntreprise(f.getEntreprise());
            d.setContact(f.getContact()); d.setAdresse(f.getAdresse());
            return d;
        }).collect(Collectors.toList());
    }

    public void delete(Long id) { repo.deleteById(id); }
}
