package com.boutique;

import com.boutique.entity.*;
import com.boutique.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProduitRepository produitRepo;
    private final ClientRepository clientRepo;
    private final CommandeRepository commandeRepo;

    public DataInitializer(ProduitRepository produitRepo,
                           ClientRepository clientRepo,
                           CommandeRepository commandeRepo) {
        this.produitRepo = produitRepo;
        this.clientRepo = clientRepo;
        this.commandeRepo = commandeRepo;
    }

    @Override
    public void run(String... args) {
        // Produits
        produitRepo.save(new Produit("Laptop Dell", "Informatique", 8500.0, 10, true));
        produitRepo.save(new Produit("Souris Logitech", "Informatique", 250.0, 50, true));
        produitRepo.save(new Produit("Clavier Mécanique", "Informatique", 450.0, 30, true));
        produitRepo.save(new Produit("Écran Samsung 24\"", "Informatique", 2200.0, 15, true));
        produitRepo.save(new Produit("Chaise Bureau", "Mobilier", 1800.0, 8, true));
        produitRepo.save(new Produit("Bureau Standing", "Mobilier", 3500.0, 5, false));

        // Clients
        clientRepo.save(new Client("Ahmed Benali", "ahmed@gmail.com"));
        clientRepo.save(new Client("Sara Idrissi", "sara@gmail.com"));
        clientRepo.save(new Client("Omar Alaoui", "omar@gmail.com"));

        // Commandes
        Client c1 = clientRepo.findAll().get(0);
        Commande cmd = new Commande();
        cmd.setClient(c1);
        cmd.setStatut(Commande.Statut.EN_PREPARATION);
        cmd.setTotal(8750.0);
        commandeRepo.save(cmd);
    }
}