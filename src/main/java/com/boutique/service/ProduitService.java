package com.boutique.service;

import com.boutique.entity.Produit;
import com.boutique.repository.ProduitRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProduitService {

    private final ProduitRepository produitRepository;

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    public List<Produit> findAll() { return produitRepository.findAll(); }

    public Produit findById(Long id) {
        return produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé"));
    }

    public Produit save(Produit produit) { return produitRepository.save(produit); }

    public void deleteById(Long id) { produitRepository.deleteById(id); }

    public void toggleActif(Long id) {
        Produit p = findById(id);
        p.setActif(!p.isActif());
        produitRepository.save(p);
    }

    public List<Produit> filtrer(String categorie, Boolean actif, Double prixMin, Double prixMax) {
        List<Produit> tous = produitRepository.findAll();
        return tous.stream()
                .filter(p -> categorie == null || categorie.isEmpty() || p.getCategorie().equals(categorie))
                .filter(p -> actif == null || p.isActif() == actif)
                .filter(p -> prixMin == null || p.getPrix() >= prixMin)
                .filter(p -> prixMax == null || p.getPrix() <= prixMax)
                .toList();
    }

    public List<String> findAllCategories() { return produitRepository.findAllCategories(); }

    public List<Object[]> getProduitsLesPlusVendus() {
        return produitRepository.findProduitsLesPlusVendus();
    }
}