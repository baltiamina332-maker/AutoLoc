package org.example.atelier1.controller;

import lombok.AllArgsConstructor;
import org.example.atelier1.domain.Equipement;
import org.example.atelier1.service.IEquipement;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/equipement")
public class EquipementController {

    private final IEquipement equipementService;

    // GET http://localhost:8081/equipement/retrieve-all-equipements
    @GetMapping("/retrieve-all-equipements")
    public List<Equipement> getEquipements() {
        List<Equipement> listEquipements = equipementService.VIEWALLEQUIPEMENTS();
        return listEquipements;
    }

    // GET http://localhost:8081/equipement/retrieve-equipement/1
    @GetMapping("/retrieve-equipement/{equipement-id}")
    public Equipement retrieveEquipement(@PathVariable("equipement-id") Long equipementId) {
        Equipement equipement = equipementService.VIEWEQUIPEMENT(equipementId);
        return equipement;
    }

    // POST http://localhost:8081/equipement/add-equipement
    @PostMapping("/add-equipement")
    public Equipement addEquipement(@RequestBody Equipement e) {
        Equipement equipement = equipementService.ADDEQUIPEMENT(e);
        return equipement;
    }

    // DELETE http://localhost:8081/equipement/remove-equipement/1
    @DeleteMapping("/remove-equipement/{equipement-id}")
    public void removeEquipement(@PathVariable("equipement-id") Long equipementId) {
        equipementService.DELETEEQUIPEMENT(equipementId);
    }

    // PUT http://localhost:8081/equipement/modify-equipement
    @PutMapping("/modify-equipement")
    public Equipement modifyEquipement(@RequestBody Equipement e) {
        Equipement equipement = equipementService.MODIFYEQUIPEMENT(e);
        return equipement;
    }
}