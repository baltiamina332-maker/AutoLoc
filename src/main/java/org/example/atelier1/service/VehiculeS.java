package org.example.atelier1.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Agence;
import org.example.atelier1.domain.Equipement;
import org.example.atelier1.domain.Vehicule;
import org.example.atelier1.repository.AgenceRepository;
import org.example.atelier1.repository.EquipementRepository;
import org.example.atelier1.repository.VehiculeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehiculeS implements IVehicule {

    private final VehiculeRepository vr;
    private final AgenceRepository agenceRepository;
    private final EquipementRepository equipementRepository;

    @Override
    public Vehicule ADDVEHICULE(Vehicule vehicule) {
        return vr.save(vehicule);
    }

    @Override
    public void DELETEVEHICULE(Long idVehicule) {
        vr.deleteById(idVehicule);
    }

    @Override
    public Vehicule MODIFYVEHICULE(Vehicule vehicule) {
        return vr.save(vehicule);
    }

    @Override
    public Vehicule VIEWVEHICULE(Long idVehicule) {
        return vr.findById(idVehicule).orElse(null);
    }

    @Override
    public List<Vehicule> VIEWALLVEHICULES() {
        return vr.findAll();
    }

    @Override
    @Transactional
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vr.findById(idVehicule)
                .orElseThrow(() -> new IllegalArgumentException("Véhicule introuvable"));

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new IllegalArgumentException("Agence introuvable"));

        vehicule.setAgence(agence);
        return vehicule;
    }

    @Override
    @Transactional
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vr.findById(idVehicule)
                .orElseThrow(() -> new IllegalArgumentException("Véhicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new IllegalArgumentException("Équipement introuvable"));

        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }

        return vehicule;
    }

    @Override
    @Transactional
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vr.findById(idVehicule)
                .orElseThrow(() -> new IllegalArgumentException("Véhicule introuvable"));

        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new IllegalArgumentException("Équipement introuvable"));

        vehicule.getEquipements().remove(equipement);
        return vehicule;
    }
}