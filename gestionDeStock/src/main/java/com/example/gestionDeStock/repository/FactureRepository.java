package com.example.gestionDeStock.repository;

//import com.gestionDestock.entity.Facture;
import com.example.gestionDeStock.entity.Facture;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FactureRepository extends JpaRepository<Facture, Long> {}
