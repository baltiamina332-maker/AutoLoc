package org.example.atelier1.controller;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.example.atelier1.domain.Employe;
import org.example.atelier1.dto.EmployeDTO;
import org.example.atelier1.service.IEmploye;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/employe")
public class EmployeController {

    private final IEmploye employeService;

    // CRUD avec l’entité

    @PostMapping("/add-employe")
    public Employe addEmploye(@RequestBody Employe employe) {
        return employeService.ADDEMPLOYE(employe);
    }

    @GetMapping("/retrieve-all-employes")
    public List<Employe> getEmployes() {
        return employeService.VIEWALLEMPLOYES();
    }

    @GetMapping("/retrieve-employe/{employe-id}")
    public Employe retrieveEmploye(@PathVariable("employe-id") Long employeId) {
        return employeService.VIEWEMPLOYE(employeId);
    }

    @PutMapping("/modify-employe")
    public Employe modifyEmploye(@RequestBody Employe employe) {
        return employeService.MODIFYEMPLOYE(employe);
    }

    @DeleteMapping("/remove-employe/{employe-id}")
    public void removeEmploye(@PathVariable("employe-id") Long employeId) {
        employeService.DELETEEMPLOYE(employeId);
    }

    // CRUD avec le DTO

    @PostMapping("/add-employe-dto")
    public EmployeDTO addEmployeDto(@Valid @RequestBody EmployeDTO dto) {
        return employeService.ADDEMPLOYE(dto);
    }

    @GetMapping("/retrieve-all-employes-dto")
    public List<EmployeDTO> getEmployesDto() {
        return employeService.VIEWALLEMPLOYESDTO();
    }

    @GetMapping("/retrieve-employe-dto/{idEmploye}")
    public EmployeDTO retrieveEmployeDto(@PathVariable("idEmploye") Long idEmploye) {
        return employeService.VIEWEMPLOYEDTO(idEmploye);
    }

    @PutMapping("/modify-employe-dto/{idEmploye}")
    public EmployeDTO modifyEmployeDto(
            @PathVariable("idEmploye") Long idEmploye,
            @Valid @RequestBody EmployeDTO dto) {
        return employeService.MODIFYEMPLOYEDTO(idEmploye, dto);
    }

    @DeleteMapping("/remove-employe-dto/{idEmploye}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeEmployeDto(@PathVariable("idEmploye") Long idEmploye) {
        employeService.DELETEEMPLOYEDTO(idEmploye);
    }

    // Affectation à une agence

    @PutMapping("/{idEmploye}/desaffecter")
    public Employe desaffecter(@PathVariable("idEmploye") Long idEmploye) {
        return employeService.desaffecterEmploye(idEmploye);
    }

    @PutMapping("/{idEmploye}/agence/{idAgence}")
    public Employe affecter(
            @PathVariable("idEmploye") Long idEmploye,
            @PathVariable("idAgence") Long idAgence) {
        return employeService.affecterEmploye(idEmploye, idAgence);
    }
}