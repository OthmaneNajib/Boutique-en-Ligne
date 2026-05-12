package com.boutique.repository;

import com.boutique.entity.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Long> {

    List<Produit> findByCategorie(String categorie);
    List<Produit> findByActif(boolean actif);
    List<Produit> findByCategorieAndActif(String categorie, boolean actif);

    @Query("SELECT p FROM Produit p WHERE p.prix BETWEEN :min AND :max")
    List<Produit> findByPrixBetween(@Param("min") Double min, @Param("max") Double max);

    @Query("SELECT DISTINCT p.categorie FROM Produit p")
    List<String> findAllCategories();

    @Query("SELECT p, SUM(lc.quantite) as total FROM Produit p JOIN p.lignesCommande lc GROUP BY p ORDER BY total DESC")
    List<Object[]> findProduitsLesPlusVendus();
}