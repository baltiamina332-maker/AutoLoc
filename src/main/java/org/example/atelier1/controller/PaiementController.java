package org.example.atelier1.controller;

import lombok.AllArgsConstructor;
import org.example.atelier1.domain.Paiement;
import org.example.atelier1.service.IPaiement;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/paiement")
public class PaiementController {

    private final IPaiement paiementService;

    // GET http://localhost:8081/paiement/retrieve-all-paiements
    @GetMapping("/retrieve-all-paiements")
    public List<Paiement> getPaiements() {
        List<Paiement> listPaiements = paiementService.VIEWALLPAIEMENTS();
        return listPaiements;
    }

    // GET http://localhost:8081/paiement/retrieve-paiement/1
    @GetMapping("/retrieve-paiement/{paiement-id}")
    public Paiement retrievePaiement(@PathVariable("paiement-id") Long paiementId) {
        Paiement paiement = paiementService.VIEWPAIEMENT(paiementId);
        return paiement;
    }

    // POST http://localhost:8081/paiement/add-paiement
    @PostMapping("/add-paiement")
    public Paiement addPaiement(@RequestBody Paiement p) {
        Paiement paiement = paiementService.ADDPAIEMENT(p);
        return paiement;
    }

    // DELETE http://localhost:8081/paiement/remove-paiement/1
    @DeleteMapping("/remove-paiement/{paiement-id}")
    public void removePaiement(@PathVariable("paiement-id") Long paiementId) {
        paiementService.DELETEPAIEMENT(paiementId);
    }

    // PUT http://localhost:8081/paiement/modify-paiement
    @PutMapping("/modify-paiement")
    public Paiement modifyPaiement(@RequestBody Paiement p) {
        Paiement paiement = paiementService.MODIFYPAIEMENT(p);
        return paiement;
    }
}