package org.example.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Equipement;
import org.example.atelier1.repository.EquipementRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipementS implements IEquipement {

    private final EquipementRepository er;

    @Override
    public Equipement ADDEQUIPEMENT(Equipement equipement) {
        return er.save(equipement);
    }

    @Override
    public void DELETEEQUIPEMENT(Long IdEquipement) {
        er.deleteById(IdEquipement);
    }

    @Override
    public Equipement MODIFYEQUIPEMENT(Equipement equipement) {
        return er.save(equipement);
    }

    @Override
    public Equipement VIEWEQUIPEMENT(Long IdEquipement) {
        return er.findById(IdEquipement).orElse(null);
    }

    @Override
    public List<Equipement> VIEWALLEQUIPEMENTS() {
        return er.findAll();
    }
}