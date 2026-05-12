package com.boutique.service;

import com.boutique.entity.*;
import com.boutique.repository.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class CommandeService {

    private final CommandeRepository commandeRepository;
    private final ProduitRepository produitRepository;
    private final LigneCommandeRepository ligneCommandeRepository;

    public CommandeService(CommandeRepository commandeRepository,
                           ProduitRepository produitRepository,
                           LigneCommandeRepository ligneCommandeRepository) {
        this.commandeRepository = commandeRepository;
        this.produitRepository = produitRepository;
        this.ligneCommandeRepository = ligneCommandeRepository;
    }

    public List<Commande> findAll() { return commandeRepository.findAll(); }

    public Commande findById(Long id) {
        return commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée"));
    }

    public Commande save(Commande commande) { return commandeRepository.save(commande); }

    public void deleteById(Long id) { commandeRepository.deleteById(id); }

    public void changerStatut(Long id, Commande.Statut statut) {
        Commande c = findById(id);
        c.setStatut(statut);
        commandeRepository.save(c);
    }

    public void ajouterLigne(Long commandeId, Long produitId, Integer quantite) {
        Commande commande = findById(commandeId);
        Produit produit = produitRepository.findById(produitId)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));

        LigneCommande ligne = new LigneCommande(commande, produit, quantite);
        ligneCommandeRepository.save(ligne);

        double total = commande.getLignes().stream()
                .mapToDouble(LigneCommande::getSousTotal).sum()
                + ligne.getSousTotal();
        commande.setTotal(total);
        commandeRepository.save(commande);
    }

    public List<Commande> filtrer(String statut, LocalDate debut, LocalDate fin) {
        List<Commande> toutes = commandeRepository.findAll();
        return toutes.stream()
                .filter(c -> statut == null || statut.isEmpty() || c.getStatut().name().equals(statut))
                .filter(c -> debut == null || !c.getDateCreation().isBefore(debut))
                .filter(c -> fin == null || !c.getDateCreation().isAfter(fin))
                .toList();
    }

    public Double getChiffreAffairesMensuel(int mois, int annee) {
        Double ca = commandeRepository.getChiffreAffairesMensuel(mois, annee);
        return ca != null ? ca : 0.0;
    }
}