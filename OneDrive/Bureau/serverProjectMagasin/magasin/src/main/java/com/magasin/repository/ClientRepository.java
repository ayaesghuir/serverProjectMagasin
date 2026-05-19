package com.magasin.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import com.magasin.model.Client;

@Repository
public interface ClientRepository extends CrudRepository<Client, Long> {
}