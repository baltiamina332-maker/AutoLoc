package org.example.atelier1.controller;

import lombok.AllArgsConstructor;
import org.example.atelier1.domain.Contrat;
import org.example.atelier1.service.IContrat;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/contrat")
public class ContratController {

    private final IContrat contratService;

    // GET http://localhost:8081/contrat/retrieve-all-contrats
    @GetMapping("/retrieve-all-contrats")
    public List<Contrat> getContrats() {
        List<Contrat> listContrats = contratService.VIEWALLCONTRATS();
        return listContrats;
    }

    // GET http://localhost:8081/contrat/retrieve-contrat/1
    @GetMapping("/retrieve-contrat/{contrat-id}")
    public Contrat retrieveContrat(@PathVariable("contrat-id") Long contratId) {
        Contrat contrat = contratService.VIEWCONTRAT(contratId);
        return contrat;
    }

    // POST http://localhost:8081/contrat/add-contrat
    @PostMapping("/add-contrat")
    public Contrat addContrat(@RequestBody Contrat c) {
        Contrat contrat = contratService.ADDCONTRAT(c);
        return contrat;
    }

    // DELETE http://localhost:8081/contrat/remove-contrat/1
    @DeleteMapping("/remove-contrat/{contrat-id}")
    public void removeContrat(@PathVariable("contrat-id") Long contratId) {
        contratService.DELETECONTRAT(contratId);
    }

    // PUT http://localhost:8081/contrat/modify-contrat
    @PutMapping("/modify-contrat")
    public Contrat modifyContrat(@RequestBody Contrat c) {
        Contrat contrat = contratService.MODIFYCONTRAT(c);
        return contrat;
    }
}