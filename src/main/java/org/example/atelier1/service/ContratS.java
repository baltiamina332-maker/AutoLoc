package org.example.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Contrat;
import org.example.atelier1.repository.ContratRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratS implements IContrat {

    private final ContratRepository cr;

    @Override
    public Contrat ADDCONTRAT(Contrat contrat) {
        return cr.save(contrat);
    }

    @Override
    public void DELETECONTRAT(Long IdContrat) {
        cr.deleteById(IdContrat);
    }

    @Override
    public Contrat MODIFYCONTRAT(Contrat contrat) {
        return cr.save(contrat);
    }

    @Override
    public Contrat VIEWCONTRAT(Long IdContrat) {
        return cr.findById(IdContrat).orElse(null);
    }

    @Override
    public List<Contrat> VIEWALLCONTRATS() {
        return List.of();
    }
}