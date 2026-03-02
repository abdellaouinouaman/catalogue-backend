package com.example.catalogue.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import com.example.catalogue.model.Produit;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {

    // فقط المنتجات المتوفرة
    List<Produit> findByDisponibleTrue();

    // البحث بالاسم
    List<Produit> findByNomContainingIgnoreCase(String nom);
}