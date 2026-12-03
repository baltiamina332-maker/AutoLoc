package org.example.atelier1.service;

import org.example.atelier1.domain.Vehicule;

import java.util.List;

public interface IVehicule {
    Vehicule ADDVEHICULE(Vehicule vehicule);
    void DELETEVEHICULE(Long IdVehicule);
    Vehicule MODIFYVEHICULE(Vehicule vehicule);
    Vehicule VIEWVEHICULE(Long IdVehicule);

    List<Vehicule> VIEWALLVEHICULES();

    Vehicule affecterVehicule(Long idVehicule, Long idAgence);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}