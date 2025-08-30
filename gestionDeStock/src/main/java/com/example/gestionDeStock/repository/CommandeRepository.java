package com.example.gestionDeStock.repository;

//import com.gestionstock.entity.Commande;
import com.example.gestionDeStock.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CommandeRepository extends JpaRepository<Commande, Long> {}
