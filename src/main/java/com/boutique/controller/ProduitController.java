package com.boutique.controller;

import com.boutique.entity.Produit;
import com.boutique.service.ProduitService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/produits")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public String liste(Model model,
                        @RequestParam(required = false) String categorie,
                        @RequestParam(required = false) Boolean actif,
                        @RequestParam(required = false) Double prixMin,
                        @RequestParam(required = false) Double prixMax) {
        model.addAttribute("produits", produitService.filtrer(categorie, actif, prixMin, prixMax));
        model.addAttribute("categories", produitService.findAllCategories());
        model.addAttribute("categorieSelectionnee", categorie);
        model.addAttribute("actifSelectionne", actif);
        model.addAttribute("prixMin", prixMin);
        model.addAttribute("prixMax", prixMax);
        return "produits/liste";
    }

    @GetMapping("/nouveau")
    public String nouveauForm(Model model) {
        model.addAttribute("produit", new Produit());
        return "produits/form";
    }

    @PostMapping("/nouveau")
    public String nouveau(@Valid @ModelAttribute Produit produit, BindingResult result) {
        if (result.hasErrors()) return "produits/form";
        produitService.save(produit);
        return "redirect:/produits";
    }

    @GetMapping("/modifier/{id}")
    public String modifierForm(@PathVariable Long id, Model model) {
        model.addAttribute("produit", produitService.findById(id));
        return "produits/form";
    }

    @PostMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id,
                           @Valid @ModelAttribute Produit produit,
                           BindingResult result) {
        if (result.hasErrors()) return "produits/form";
        produit.setId(id);
        produitService.save(produit);
        return "redirect:/produits";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        produitService.deleteById(id);
        return "redirect:/produits";
    }

    @GetMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        produitService.toggleActif(id);
        return "redirect:/produits";
    }
}