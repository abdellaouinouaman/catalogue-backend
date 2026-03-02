package com.example.catalogue.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.catalogue.model.Category;
import com.example.catalogue.service.CategorieService;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class CategorieController {

    private final CategorieService categorieService;

    @GetMapping
    public List<Category> getAll() {
        return categorieService.getAllCategories();
    }

    @PostMapping
    public Category add(@RequestBody Category category) {
        return categorieService.saveCategorie(category);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        categorieService.deleteCategorie(id);
    }
}