package com.example.catalogue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.example.catalogue.model.Commande;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {

    // Commandes par status
    List<Commande> findByStatus(String status);

}