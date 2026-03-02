package com.example.catalogue.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import com.example.catalogue.model.Category;
@Repository
public interface CategorieRepository extends JpaRepository<Category, Long> {

    // Chercher catégorie par nom
    Optional<Category> findByNom(String nom);
}