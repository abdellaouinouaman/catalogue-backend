package com.example.catalogue.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import com.example.catalogue.model.Produit;
import com.example.catalogue.repository.ProduitRepository;

@Service
@RequiredArgsConstructor
public class ProduitService {

    private final ProduitRepository produitRepository;

    // 🔎 جميع المنتجات مع الألوان
    public List<Produit> getAllProduits() {
        return produitRepository.findAll(); // fetch couleurs via OneToMany
    }

    // ✅ المنتجات المتوفرة فقط
    public List<Produit> getProduitsDisponibles() {
        return produitRepository.findByDisponibleTrue();
    }

    // 🔍 بحث بالاسم
    public List<Produit> searchByNom(String nom) {
        return produitRepository.findByNomContainingIgnoreCase(nom);
    }

    // ➕ إضافة منتج
    public Produit saveProduit(Produit produit) {
        // كل لون مربوط بالمنتوج قبل الحفظ
        if (produit.getCouleurs() != null) {
            produit.getCouleurs().forEach(c -> c.setProduit(produit));
        }
        return produitRepository.save(produit);
    }

    // ❌ حذف منتوج
    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }

    // ✏️ تعديل منتوج
    public Produit updateProduit(Long id, Produit newProduit) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        produit.setNom(newProduit.getNom());
        produit.setDescription(newProduit.getDescription());
        produit.setPrix(newProduit.getPrix());
        produit.setDisponible(newProduit.isDisponible());
        produit.setImageUrl(newProduit.getImageUrl());

        // تحديث الألوان
        if (newProduit.getCouleurs() != null) {
            newProduit.getCouleurs().forEach(c -> c.setProduit(produit));
            produit.setCouleurs(newProduit.getCouleurs());
        }

        return produitRepository.save(produit);
    }
}