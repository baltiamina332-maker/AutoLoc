package org.example.atelier1.service;

import org.example.atelier1.domain.Paiement;

import java.util.List;

public interface IPaiement {
    Paiement ADDPAIEMENT(Paiement paiement);
    void DELETEPAIEMENT(Long IdPaiement);
    Paiement MODIFYPAIEMENT(Paiement paiement);
    Paiement VIEWPAIEMENT(Long IdPaiement);

    List<Paiement> VIEWALLPAIEMENTS();
}