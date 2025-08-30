package com.example.gestionDeStock.repository;

//import com.gestionstock.entity.Produit;
import com.example.gestionDeStock.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProduitRepository extends JpaRepository<Produit, Long> {}
