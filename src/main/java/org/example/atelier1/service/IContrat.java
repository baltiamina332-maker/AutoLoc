package org.example.atelier1.service;

import org.example.atelier1.domain.Contrat;

import java.util.List;

public interface IContrat {
    Contrat ADDCONTRAT(Contrat contrat);
    void DELETECONTRAT(Long IdContrat);
    Contrat MODIFYCONTRAT(Contrat contrat);
    Contrat VIEWCONTRAT(Long IdContrat);

    List<Contrat> VIEWALLCONTRATS();
}