package com.magasin.controller;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.magasin.model.Produit;
import com.magasin.service.ProduitService;

@RestController
public class ProduitController {

    @Autowired
    private ProduitService produitService;

    @GetMapping("/produits")
    public Iterable<Produit> getProduits() {
        return produitService.getProduits();
    }

    @GetMapping("/produit/{id}")
    public Produit getProduit(@PathVariable("id") Long id) {
        Optional<Produit> produit = produitService.getProduit(id);
        return produit.isPresent() ? produit.get() : null;
    }

    @PostMapping("/produit")
    public Produit createProduit(@RequestBody Produit produit) {
        return produitService.saveProduit(produit);
    }

    @PutMapping("/produit/{id}")
    public Produit updateProduit(@PathVariable("id") Long id,
                                 @RequestBody Produit produit) {
        Optional<Produit> p = produitService.getProduit(id);
        if (p.isPresent()) {
            Produit current = p.get();
            if (produit.getNom()         != null) current.setNom(produit.getNom());
            if (produit.getDescription() != null) current.setDescription(produit.getDescription());
            if (produit.getPrix()        != null) current.setPrix(produit.getPrix());
            if (produit.getStock()       != null) current.setStock(produit.getStock());
            return produitService.saveProduit(current);
        }
        return null;
    }

    @DeleteMapping("/produit/{id}")
    public void deleteProduit(@PathVariable("id") Long id) {
        produitService.deleteProduit(id);
    }
}