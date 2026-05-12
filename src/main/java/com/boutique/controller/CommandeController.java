package com.boutique.controller;

import com.boutique.entity.Commande;
import com.boutique.service.*;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@Controller
@RequestMapping("/commandes")
public class CommandeController {

    private final CommandeService commandeService;
    private final ClientService clientService;
    private final ProduitService produitService;

    public CommandeController(CommandeService commandeService,
                              ClientService clientService,
                              ProduitService produitService) {
        this.commandeService = commandeService;
        this.clientService = clientService;
        this.produitService = produitService;
    }

    @GetMapping
    public String liste(Model model,
                        @RequestParam(required = false) String statut,
                        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
                        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        model.addAttribute("commandes", commandeService.filtrer(statut, debut, fin));
        model.addAttribute("statuts", Commande.Statut.values());
        model.addAttribute("statutSelectionne", statut);
        model.addAttribute("debut", debut);
        model.addAttribute("fin", fin);
        // Statistiques
        LocalDate now = LocalDate.now();
        model.addAttribute("chiffreAffaires", commandeService.getChiffreAffairesMensuel(now.getMonthValue(), now.getYear()));
        return "commandes/liste";
    }

    @GetMapping("/nouvelle")
    public String nouvelleForm(Model model) {
        model.addAttribute("commande", new Commande());
        model.addAttribute("clients", clientService.findAll());
        return "commandes/form";
    }

    @PostMapping("/nouvelle")
    public String nouvelle(@ModelAttribute Commande commande,
                           @RequestParam Long clientId) {
        commande.setClient(clientService.findById(clientId));
        Commande saved = commandeService.save(commande);
        return "redirect:/commandes/detail/" + saved.getId();
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("commande", commandeService.findById(id));
        model.addAttribute("produits", produitService.findAll());
        model.addAttribute("statuts", Commande.Statut.values());
        return "commandes/detail";
    }

    @PostMapping("/detail/{id}/ajouterLigne")
    public String ajouterLigne(@PathVariable Long id,
                               @RequestParam Long produitId,
                               @RequestParam Integer quantite) {
        commandeService.ajouterLigne(id, produitId, quantite);
        return "redirect:/commandes/detail/" + id;
    }

    @PostMapping("/detail/{id}/statut")
    public String changerStatut(@PathVariable Long id,
                                @RequestParam Commande.Statut statut) {
        commandeService.changerStatut(id, statut);
        return "redirect:/commandes/detail/" + id;
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        commandeService.deleteById(id);
        return "redirect:/commandes";
    }
}