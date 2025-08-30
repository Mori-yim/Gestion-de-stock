package com.example.gestionDeStock.repository;

//import com.gestionstock.entity.Client;
import com.example.gestionDeStock.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClientRepository extends JpaRepository<Client, Long> {}
