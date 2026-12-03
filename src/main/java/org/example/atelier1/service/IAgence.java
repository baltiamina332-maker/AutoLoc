package org.example.atelier1.service;

import org.example.atelier1.domain.Agence;

import java.util.List;

public interface IAgence {
    Agence ADDAGENCE(Agence agence);
    void DELETEAGENCE(Long IdAgence);
    Agence MODIFYAGENCE(Agence agence);
    Agence VIEWAGENCE(Long agence);

    List<Agence> VIEWALLAGENCES();
}
