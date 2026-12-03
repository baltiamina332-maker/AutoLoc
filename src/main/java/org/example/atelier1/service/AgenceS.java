package org.example.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Agence;
import org.example.atelier1.repository.AgenceRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor

public class AgenceS implements IAgence {
    private final AgenceRepository ar ;


    @Override
    public Agence ADDAGENCE(Agence agence) {
        return ar.save(agence);
    }

    @Override
    public void DELETEAGENCE(Long IdAgence) {
            ar.deleteById(IdAgence);
    }

    @Override
    public Agence MODIFYAGENCE(Agence agence) {
        return ar.save(agence);
    }

    @Override
    public Agence VIEWAGENCE(Long agence) {
        return ar.findById(agence).orElse(null);
    }

    @Override
    public List<Agence> VIEWALLAGENCES() {
        return List.of();
    }
}

