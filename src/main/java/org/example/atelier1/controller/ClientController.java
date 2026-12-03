package org.example.atelier1.controller;

import lombok.AllArgsConstructor;
import org.example.atelier1.domain.Client;
import org.example.atelier1.service.IClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/client")
public class ClientController {

    private final IClient clientService;

    // GET http://localhost:8081/client/retrieve-all-clients
    @GetMapping("/retrieve-all-clients")
    public List<Client> getClients() {
        List<Client> listClients = clientService.VIEWALLCLIENTS();
        return listClients;
    }

    // GET http://localhost:8081/client/retrieve-client/1
    @GetMapping("/retrieve-client/{client-id}")
    public Client retrieveClient(@PathVariable("client-id") Long clientId) {
        Client client = clientService.VIEWCLIENT(clientId);
        return client;
    }

    // POST http://localhost:8081/client/add-client
    @PostMapping("/add-client")
    public Client addClient(@RequestBody Client c) {
        Client client = clientService.ADDCLIENT(c);
        return client;
    }

    // DELETE http://localhost:8081/client/remove-client/1
    @DeleteMapping("/remove-client/{client-id}")
    public void removeClient(@PathVariable("client-id") Long clientId) {
        clientService.DELETECLIENT(clientId);
    }

    // PUT http://localhost:8081/client/modify-client
    @PutMapping("/modify-client")
    public Client modifyClient(@RequestBody Client c) {
        Client client = clientService.MODIFYCLIENT(c);
        return client;
    }
}