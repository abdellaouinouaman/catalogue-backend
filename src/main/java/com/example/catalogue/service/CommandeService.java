package com.example.catalogue.service;

import com.example.catalogue.model.Commande;
import com.example.catalogue.repository.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;

    @Autowired
    public CommandeService(CommandeRepository commandeRepository) {
        this.commandeRepository = commandeRepository;
    }

    // Retourne toutes les commandes
    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    // Retourne une commande par ID
    public Optional<Commande> getCommandeById(Long id) {
        return commandeRepository.findById(id);
    }

    // Retourne les commandes par status
    public List<Commande> getCommandesByStatus(String status) {
        return commandeRepository.findByStatus(status);
    }

    // Sauvegarder ou mettre à jour une commande
    public Commande saveCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    // Supprimer une commande par ID
    public void deleteCommande(Long id) {
        commandeRepository.deleteById(id);
    }

    // Optionnel : rechercher commandes par email client

}