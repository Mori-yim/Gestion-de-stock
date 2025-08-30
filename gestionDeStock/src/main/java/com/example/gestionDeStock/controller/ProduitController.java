/*
 * ProduitController.java
 * REST controller exposing endpoints to manage products.
 *
 * Endpoints:
 * - GET /api/produits : list all products (returns List<ProduitDTO>)
 * - POST /api/produits : create a product (accepts ProduitDTO JSON body)
 * - DELETE /api/produits/{id} : delete product by id
 *
 * Explanation:
 * - @RestController combines @Controller and @ResponseBody which means controller methods return JSON.
 * - @RequestMapping sets the base path for all endpoints in this controller.
 * - Methods use ResponseEntity to control HTTP status codes.
 */

package com.example.gestionDeStock.controller;


//import com.gestionstock.service.ProduitService;
import com.example.gestionDeStock.dto.ProduitDTO;
import com.example.gestionDeStock.service.ProduitService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {
    private final ProduitService service;
    public ProduitController(ProduitService service) { this.service = service; }

    @GetMapping
    public List<ProduitDTO> list() { return service.findAll(); }

    @PostMapping
    public ResponseEntity<ProduitDTO> create(@RequestBody ProduitDTO dto) { return ResponseEntity.ok(service.create(dto)); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
