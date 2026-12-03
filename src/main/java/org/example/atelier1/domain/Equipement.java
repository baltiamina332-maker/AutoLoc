package org.example.atelier1.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "equipement")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Equipement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idEquipement;

    @Column(nullable = false)
    private String libelle;

    // à garder seulement si ta classe a déjà cette liste
    @ManyToMany(mappedBy = "equipements")
    @JsonIgnoreProperties("equipements")
    private List<Vehicule> vehicules = new ArrayList<>();
    public Long getIdEquipement() {
        return idEquipement;
    }

    public String getLibelle() {
        return libelle;
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }

    public void setIdEquipement(Long idEquipement) {
        this.idEquipement = idEquipement;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public void setVehicules(List<Vehicule> vehicules) {
        this.vehicules = vehicules;
    }
}
