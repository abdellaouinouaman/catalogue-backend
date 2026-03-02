package com.example.catalogue.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "produit_couleurs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProduitCouleur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // اللون بالـ HEX (#ff0000) أو بالاسم
    @Column(nullable = false, length = 7)
    private String hex;

    @ManyToOne
    @JoinColumn(name = "produit_id", nullable = false)
    private Produit produit;
}