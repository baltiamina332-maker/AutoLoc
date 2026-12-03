package org.example.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Maintenance;
import org.example.atelier1.repository.MaintenanceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MaintenanceS implements IMaintenance {

    private final MaintenanceRepository mr;

    @Override
    public Maintenance ADDMAINTENANCE(Maintenance maintenance) {
        return mr.save(maintenance);
    }

    @Override
    public void DELETEMAINTENANCE(Long IdMaintenance) {
        mr.deleteById(IdMaintenance);
    }

    @Override
    public Maintenance MODIFYMAINTENANCE(Maintenance maintenance) {
        return mr.save(maintenance);
    }

    @Override
    public Maintenance VIEWMAINTENANCE(Long IdMaintenance) {
        return mr.findById(IdMaintenance).orElse(null);
    }

    @Override
    public List<Maintenance> VIEWALLMAINTENANCES() {
        return mr.findAll();
    }
}