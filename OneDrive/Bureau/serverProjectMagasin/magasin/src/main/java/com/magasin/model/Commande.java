package com.magasin.model;

import jakarta.persistence.*;
import lombok.Data;
import java.util.Date;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@Entity
@Table(name = "commandes")
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_commande")
    private Date dateCommande;

    @Column(name = "statut")
    private String statut;

    @ManyToOne
    @JoinColumn(name = "client_id")
    @JsonIgnoreProperties("commandes")
    private Client client;

    @ManyToMany
    @JoinTable(
        name = "commande_produits",
        joinColumns = @JoinColumn(name = "commande_id"),
        inverseJoinColumns = @JoinColumn(name = "produit_id")
    )
    private List<Produit> produits;
}