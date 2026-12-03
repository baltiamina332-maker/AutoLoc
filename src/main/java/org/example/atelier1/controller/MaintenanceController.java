package org.example.atelier1.controller;

import lombok.AllArgsConstructor;
import org.example.atelier1.domain.Maintenance;
import org.example.atelier1.service.IMaintenance;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/maintenance")
public class MaintenanceController {

    private final IMaintenance maintenanceService;

    // GET http://localhost:8081/maintenance/retrieve-all-maintenances
    @GetMapping("/retrieve-all-maintenances")
    public List<Maintenance> getMaintenances() {
        List<Maintenance> listMaintenances = maintenanceService.VIEWALLMAINTENANCES();
        return listMaintenances;
    }

    // GET http://localhost:8081/maintenance/retrieve-maintenance/1
    @GetMapping("/retrieve-maintenance/{maintenance-id}")
    public Maintenance retrieveMaintenance(@PathVariable("maintenance-id") Long maintenanceId) {
        Maintenance maintenance = maintenanceService.VIEWMAINTENANCE(maintenanceId);
        return maintenance;
    }

    // POST http://localhost:8081/maintenance/add-maintenance
    @PostMapping("/add-maintenance")
    public Maintenance addMaintenance(@RequestBody Maintenance m) {
        Maintenance maintenance = maintenanceService.ADDMAINTENANCE(m);
        return maintenance;
    }

    // DELETE http://localhost:8081/maintenance/remove-maintenance/1
    @DeleteMapping("/remove-maintenance/{maintenance-id}")
    public void removeMaintenance(@PathVariable("maintenance-id") Long maintenanceId) {
        maintenanceService.DELETEMAINTENANCE(maintenanceId);
    }

    // PUT http://localhost:8081/maintenance/modify-maintenance
    @PutMapping("/modify-maintenance")
    public Maintenance modifyMaintenance(@RequestBody Maintenance m) {
        Maintenance maintenance = maintenanceService.MODIFYMAINTENANCE(m);
        return maintenance;
    }
}