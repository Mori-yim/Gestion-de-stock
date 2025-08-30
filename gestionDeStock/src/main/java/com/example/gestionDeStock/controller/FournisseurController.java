/*
 * FournisseurController.java
 * REST controller for fournisseurs.
 *
 * Exposes:
 * - GET /api/fournisseurs to list fournisseurs
 * - POST /api/fournisseurs to create
 * - DELETE /api/fournisseurs/{id} to delete
 *
 * For create/update operations, consider returning URI of created resource (Location header).
 */

package com.example.gestionDeStock.controller;

import com.example.gestionDeStock.dto.FournisseurDTO;
import com.example.gestionDeStock.service.FournisseurService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fournisseurs")
public class FournisseurController {
    private final FournisseurService service;
    public FournisseurController(FournisseurService service) { this.service = service; }

    @GetMapping
    public ResponseEntity<List<FournisseurDTO>> list() { return ResponseEntity.ok(service.findAll()); }

    @PostMapping
    public ResponseEntity<FournisseurDTO> create(@RequestBody FournisseurDTO dto) { return ResponseEntity.ok(service.save(dto)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
