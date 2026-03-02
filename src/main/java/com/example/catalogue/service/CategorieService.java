package com.example.catalogue.service;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.catalogue.model.Category;
import com.example.catalogue.repository.CategorieRepository;

@Service
@RequiredArgsConstructor
public class CategorieService {

    private final CategorieRepository categorieRepository;

    public List<Category> getAllCategories() {
        return categorieRepository.findAll();
    }

    public Category saveCategorie(Category categorie) {
        return categorieRepository.save(categorie);
    }

    public void deleteCategorie(Long id) {
        categorieRepository.deleteById(id);
    }
}
