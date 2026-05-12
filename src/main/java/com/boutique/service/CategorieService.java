package com.boutique.service;

import com.boutique.entity.Categorie;
import com.boutique.repository.CategorieRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategorieService {

    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public List<Categorie> findAll() { return categorieRepository.findAll(); }

    public Categorie findById(Long id) {
        return categorieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée"));
    }

    public Categorie save(Categorie categorie) { return categorieRepository.save(categorie); }

    public void deleteById(Long id) { categorieRepository.deleteById(id); }
}
