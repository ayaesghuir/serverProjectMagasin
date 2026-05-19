package com.magasin.controller;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.magasin.model.Client;
import com.magasin.service.ClientService;

@RestController
public class ClientController {

    @Autowired
    private ClientService clientService;

    @GetMapping("/clients")
    public Iterable<Client> getClients() {
        return clientService.getClients();
    }

    @GetMapping("/client/{id}")
    public Client getClient(@PathVariable("id") Long id) {
        Optional<Client> client = clientService.getClient(id);
        return client.isPresent() ? client.get() : null;
    }

    @PostMapping("/client")
    public Client createClient(@RequestBody Client client) {
        return clientService.saveClient(client);
    }

    @PutMapping("/client/{id}")
    public Client updateClient(@PathVariable("id") Long id,
                               @RequestBody Client client) {
        Optional<Client> c = clientService.getClient(id);
        if (c.isPresent()) {
            Client current = c.get();
            if (client.getNom()       != null) current.setNom(client.getNom());
            if (client.getPrenom()    != null) current.setPrenom(client.getPrenom());
            if (client.getEmail()     != null) current.setEmail(client.getEmail());
            if (client.getTelephone() != null) current.setTelephone(client.getTelephone());
            return clientService.saveClient(current);
        }
        return null;
    }

    @DeleteMapping("/client/{id}")
    public void deleteClient(@PathVariable("id") Long id) {
        clientService.deleteClient(id);
    }
}