package com.magasin.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.magasin.model.Commande;

@Repository
public interface CommandeRepository extends CrudRepository<Commande, Long> {
}