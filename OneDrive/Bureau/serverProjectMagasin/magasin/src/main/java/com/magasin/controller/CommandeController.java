package com.magasin.controller;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.magasin.model.Commande;
import com.magasin.service.CommandeService;

@RestController
public class CommandeController {

    @Autowired
    private CommandeService commandeService;

    @GetMapping("/commandes")
    public Iterable<Commande> getCommandes() {
        return commandeService.getCommandes();
    }

    @GetMapping("/commande/{id}")
    public Commande getCommande(@PathVariable("id") Long id) {
        Optional<Commande> commande = commandeService.getCommande(id);
        return commande.isPresent() ? commande.get() : null;
    }

    @PostMapping("/commande")
    public Commande createCommande(@RequestBody Commande commande) {
        return commandeService.saveCommande(commande);
    }

    @DeleteMapping("/commande/{id}")
    public void deleteCommande(@PathVariable("id") Long id) {
        commandeService.deleteCommande(id);
    }
}