package org.example.atelier1.service;

import org.example.atelier1.domain.Client;

import java.util.List;


public interface IClient {
    Client ADDCLIENT(Client client);
    void DELETECLIENT(Long IdClient);
    Client MODIFYCLIENT(Client client);


    Client VIEWCLIENT(Long IdClient);

    List<Client> VIEWALLCLIENTS();
}