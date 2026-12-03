package org.example.atelier1.service;

import org.example.atelier1.domain.Employe;
import org.example.atelier1.dto.EmployeDTO;

import java.util.List;

public interface IEmploye {

    Employe ADDEMPLOYE(Employe employe);
    List<Employe> VIEWALLEMPLOYES();
    Employe VIEWEMPLOYE(Long idEmploye);
    Employe MODIFYEMPLOYE(Employe employe);
    void DELETEEMPLOYE(Long idEmploye);

    EmployeDTO ADDEMPLOYE(EmployeDTO dto);
    List<EmployeDTO> VIEWALLEMPLOYESDTO();
    EmployeDTO VIEWEMPLOYEDTO(Long idEmploye);
    EmployeDTO MODIFYEMPLOYEDTO(Long idEmploye, EmployeDTO dto);
    void DELETEEMPLOYEDTO(Long idEmploye);

    Employe desaffecterEmploye(Long idEmploye);
    Employe affecterEmploye(Long idEmploye, Long idAgence);
}