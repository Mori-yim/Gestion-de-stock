/*
 * ProduitService.java
 * Service responsible for business logic related to Produit (Product).
 *
 * Detailed line-by-line explanations:
 * - The service is annotated with @Service and @Transactional to be managed by Spring and
 *   to ensure DB operations run in a transaction.
 * - produitRepository: used to perform CRUD on Produit table.
 * - categorieRepository / fournisseurRepository: used to fetch linked entities when creating/updating a product.
 * - create(): maps DTO fields to a Produit entity, resolves related entities if IDs are provided,
 *   saves the product, and returns the DTO updated with the generated ID.
 * - findAll(): loads all produits from DB, converts them into DTOs, including related ids.
 * - delete(): removes the product by id.
 *
 * You can replace the simple DTO mapping here with ModelMapper or MapStruct for larger projects.
 */

package com.example.gestionDeStock.service;

//import com.gestionstock.dto.ProduitDTO;
//import com.gestionstock.entity.Categorie;
//import com.gestionstock.entity.Fournisseur;
//import com.gestionstock.entity.Produit;
//import com.gestionstock.repository.CategorieRepository;
//import com.gestionstock.repository.FournisseurRepository;
//import com.gestionstock.repository.ProduitRepository;
import com.example.gestionDeStock.dto.ProduitDTO;
import com.example.gestionDeStock.entity.Categorie;
import com.example.gestionDeStock.entity.Fournisseur;
import com.example.gestionDeStock.entity.Produit;
import com.example.gestionDeStock.repository.CategorieRepository;
import com.example.gestionDeStock.repository.FournisseurRepository;
import com.example.gestionDeStock.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class ProduitService {
    private final ProduitRepository produitRepository;
    private final CategorieRepository categorieRepository;
    private final FournisseurRepository fournisseurRepository;

    public ProduitService(ProduitRepository produitRepository, CategorieRepository categorieRepository, FournisseurRepository fournisseurRepository) {
        this.produitRepository = produitRepository;
        this.categorieRepository = categorieRepository;
        this.fournisseurRepository = fournisseurRepository;
    }

    public ProduitDTO create(ProduitDTO dto) {
        Categorie cat = dto.getCategorieId() == null ? null : categorieRepository.findById(dto.getCategorieId()).orElse(null);
        Fournisseur f = dto.getFournisseurId() == null ? null : fournisseurRepository.findById(dto.getFournisseurId()).orElse(null);
        Produit p = new Produit();
        p.setNom(dto.getNom()); p.setPrix(dto.getPrix()); p.setQuantite(dto.getQuantite());
        p.setCategorie(cat); p.setFournisseur(f);
        Produit saved = produitRepository.save(p);
        dto.setId(saved.getId());
        return dto;
    }

    public List<ProduitDTO> findAll() {
        return produitRepository.findAll().stream().map(p -> {
            ProduitDTO d = new ProduitDTO();
            d.setId(p.getId()); d.setNom(p.getNom()); d.setPrix(p.getPrix()); d.setQuantite(p.getQuantite());
            d.setCategorieId(p.getCategorie() != null ? p.getCategorie().getId() : null);
            d.setFournisseurId(p.getFournisseur() != null ? p.getFournisseur().getId() : null);
            return d;
        }).collect(Collectors.toList());
    }

    public void delete(Long id) { produitRepository.deleteById(id); }
}
