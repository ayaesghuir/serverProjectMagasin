package com.magasin.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.magasin.model.Produit;

@Repository
public interface ProduitRepository extends CrudRepository<Produit, Long> {
}