package com.example.gestionDeStock.repository;

//import com.gestionstock.entity.Fournisseur;
import com.example.gestionDeStock.entity.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {}
