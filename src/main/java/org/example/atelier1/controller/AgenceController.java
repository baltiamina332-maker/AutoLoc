package org.example.atelier1.controller;

import lombok.AllArgsConstructor;
import org.example.atelier1.domain.Agence;
import org.example.atelier1.service.IAgence;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/agence")
public class AgenceController {

    private final IAgence agenceService;

    // GET http://localhost:8081/agence/retrieve-all-agences
    @GetMapping("/retrieve-all-agences")
    public List<Agence> getAgences() {
        List<Agence> listAgences = agenceService.VIEWALLAGENCES();
        return listAgences;
    }

    // GET http://localhost:8081/agence/retrieve-agence/1
    @GetMapping("/retrieve-agence/{agence-id}")
    public Agence retrieveAgence(@PathVariable("agence-id") Long agenceId) {
        Agence agence = agenceService.VIEWAGENCE(agenceId);
        return agence;
    }

    // POST http://localhost:8081/agence/add-agence
    @PostMapping("/add-agence")
    public Agence addAgence(@RequestBody Agence a) {
        Agence agence = agenceService.ADDAGENCE(a);
        return agence;
    }

    // DELETE http://localhost:8081/agence/remove-agence/1
    @DeleteMapping("/remove-agence/{agence-id}")
    public void removeAgence(@PathVariable("agence-id") Long agenceId) {
        agenceService.DELETEAGENCE(agenceId);
    }

    // PUT http://localhost:8081/agence/modify-agence
    @PutMapping("/modify-agence")
    public Agence modifyAgence(@RequestBody Agence a) {
        Agence agence = agenceService.MODIFYAGENCE(a);
        return agence;
    }
}