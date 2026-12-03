package org.example.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Client;
import org.example.atelier1.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientS implements IClient {

    private final ClientRepository cr;

    @Override
    public Client ADDCLIENT(Client client) {
        return cr.save(client);
    }

    @Override
    public void DELETECLIENT(Long IdClient) {
        cr.deleteById(IdClient);
    }

    @Override
    public Client MODIFYCLIENT(Client client) {
        return cr.save(client);
    }

    @Override
    public Client VIEWCLIENT(Long IdClient) {
        return cr.findById(IdClient).orElse(null);
    }

    @Override
    public List<Client> VIEWALLCLIENTS() {
        return cr.findAll();
    }
}