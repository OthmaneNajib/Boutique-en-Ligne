package com.boutique.repository;

import com.boutique.entity.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDate;
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {

    List<Commande> findByStatut(Commande.Statut statut);
    List<Commande> findByClientId(Long clientId);

    @Query("SELECT c FROM Commande c WHERE c.dateCreation BETWEEN :debut AND :fin")
    List<Commande> findByPeriode(@Param("debut") LocalDate debut, @Param("fin") LocalDate fin);

    @Query("SELECT SUM(c.total) FROM Commande c WHERE MONTH(c.dateCreation) = :mois AND YEAR(c.dateCreation) = :annee")
    Double getChiffreAffairesMensuel(@Param("mois") int mois, @Param("annee") int annee);
}