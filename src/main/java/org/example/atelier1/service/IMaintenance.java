package org.example.atelier1.service;

import org.example.atelier1.domain.Maintenance;

import java.util.List;

public interface IMaintenance {
    Maintenance ADDMAINTENANCE(Maintenance maintenance);
    void DELETEMAINTENANCE(Long IdMaintenance);
    Maintenance MODIFYMAINTENANCE(Maintenance maintenance);
    Maintenance VIEWMAINTENANCE(Long IdMaintenance);

    List<Maintenance> VIEWALLMAINTENANCES();
}