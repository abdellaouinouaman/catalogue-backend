package com.example.catalogue.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "produits")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String nom;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(length = 500)
    private String imageUrl;  // رابط الصورة: مثال http://localhost:8080/images/gilet.jpeg

    @Column(nullable = false)
    private Double prix;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Category categorie;

    @Column(nullable = false)
    private boolean disponible = true;

    @Column(nullable = false)
    private int quantite = 1;  // كمية المنتج

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "produit", cascade = CascadeType.ALL)
    private List<ProduitCouleur> couleurs;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}