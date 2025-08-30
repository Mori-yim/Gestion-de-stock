package com.example.gestionDeStock.repository;


import com.example.gestionDeStock.entity.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {}
