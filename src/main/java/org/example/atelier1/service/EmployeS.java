package org.example.atelier1.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Agence;
import org.example.atelier1.domain.Employe;
import org.example.atelier1.dto.EmployeDTO;
import org.example.atelier1.mapper.EmployeMapper;
import org.example.atelier1.repository.AgenceRepository;
import org.example.atelier1.repository.EmployeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeS implements IEmploye {

    private final EmployeRepository er;
    private final AgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    // CRUD avec l’entité

    @Override
    public Employe ADDEMPLOYE(Employe employe) {
        return er.save(employe);
    }

    @Override
    public List<Employe> VIEWALLEMPLOYES() {
        return er.findAll();
    }

    @Override
    public Employe VIEWEMPLOYE(Long idEmploye) {
        return er.findById(idEmploye).orElse(null);
    }

    @Override
    public Employe MODIFYEMPLOYE(Employe employe) {
        return er.save(employe);
    }

    @Override
    public void DELETEEMPLOYE(Long idEmploye) {
        er.deleteById(idEmploye);
    }

    // CRUD avec le DTO

    @Override
    public EmployeDTO ADDEMPLOYE(EmployeDTO dto) {
        Employe employe = employeMapper.toEntity(dto);
        Employe employeEnregistre = ADDEMPLOYE(employe);
        return employeMapper.toDto(employeEnregistre);
    }

    @Override
    public List<EmployeDTO> VIEWALLEMPLOYESDTO() {
        return VIEWALLEMPLOYES().stream()
                .map(employeMapper::toDto)
                .toList();
    }

    @Override
    public EmployeDTO VIEWEMPLOYEDTO(Long idEmploye) {
        return employeMapper.toDto(trouverEmploye(idEmploye));
    }

    @Override
    @Transactional
    public EmployeDTO MODIFYEMPLOYEDTO(Long idEmploye, EmployeDTO dto) {
        Employe employe = trouverEmploye(idEmploye);
        employeMapper.updateEntity(dto, employe);
        return employeMapper.toDto(MODIFYEMPLOYE(employe));
    }

    @Override
    @Transactional
    public void DELETEEMPLOYEDTO(Long idEmploye) {
        er.delete(trouverEmploye(idEmploye));
    }

    // Affectation à une agence

    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = er.findById(idEmploye)
                .orElseThrow(() -> new IllegalArgumentException("Employé introuvable"));

        employe.setAgence(null);
        return employe;
    }

    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = er.findById(idEmploye)
                .orElseThrow(() -> new IllegalArgumentException("Employé introuvable"));

        if (employe.getAgence() != null) {
            throw new IllegalStateException("L'employé doit d'abord être désaffecté");
        }

        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new IllegalArgumentException("Agence introuvable"));

        employe.setAgence(agence);
        return employe;
    }

    private Employe trouverEmploye(Long idEmploye) {
        return er.findById(idEmploye)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Employé introuvable"));
    }
}