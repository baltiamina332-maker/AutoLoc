package org.example.atelier1.service;

import org.example.atelier1.domain.Equipement;

import java.util.List;

public interface IEquipement {
    Equipement ADDEQUIPEMENT(Equipement equipement);
    void DELETEEQUIPEMENT(Long IdEquipement);
    Equipement MODIFYEQUIPEMENT(Equipement equipement);
    Equipement VIEWEQUIPEMENT(Long IdEquipement);

    List<Equipement> VIEWALLEQUIPEMENTS();
}