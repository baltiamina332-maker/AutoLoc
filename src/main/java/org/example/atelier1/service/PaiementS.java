package org.example.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Paiement;
import org.example.atelier1.repository.PaiementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PaiementS implements IPaiement {

    private final PaiementRepository pr;

    @Override
    public Paiement ADDPAIEMENT(Paiement paiement) {
        return pr.save(paiement);
    }

    @Override
    public void DELETEPAIEMENT(Long IdPaiement) {
        pr.deleteById(IdPaiement);
    }

    @Override
    public Paiement MODIFYPAIEMENT(Paiement paiement) {
        return pr.save(paiement);
    }

    @Override
    public Paiement VIEWPAIEMENT(Long IdPaiement) {
        return pr.findById(IdPaiement).orElse(null);
    }

    @Override
    public List<Paiement> VIEWALLPAIEMENTS() {
        return pr.findAll();
    }
}