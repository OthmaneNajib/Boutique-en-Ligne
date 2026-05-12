package com.boutique.controller;

import com.boutique.entity.Client;
import com.boutique.service.ClientService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    public ClientController(ClientService clientService) {
        this.clientService = clientService;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("clients", clientService.findAll());
        return "clients/liste";
    }

    @GetMapping("/nouveau")
    public String nouveauForm(Model model) {
        model.addAttribute("client", new Client());
        return "clients/form";
    }

    @PostMapping("/nouveau")
    public String nouveau(@Valid @ModelAttribute Client client, BindingResult result) {
        if (result.hasErrors()) return "clients/form";
        clientService.save(client);
        return "redirect:/clients";
    }

    @GetMapping("/modifier/{id}")
    public String modifierForm(@PathVariable Long id, Model model) {
        model.addAttribute("client", clientService.findById(id));
        return "clients/form";
    }

    @PostMapping("/modifier/{id}")
    public String modifier(@PathVariable Long id,
                           @Valid @ModelAttribute Client client,
                           BindingResult result) {
        if (result.hasErrors()) return "clients/form";
        client.setId(id);
        clientService.save(client);
        return "redirect:/clients";
    }

    @GetMapping("/supprimer/{id}")
    public String supprimer(@PathVariable Long id) {
        clientService.deleteById(id);
        return "redirect:/clients";
    }
}