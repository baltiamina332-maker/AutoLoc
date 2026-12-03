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
@Table(name = "agence")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Agence {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAgence;

    @Column(nullable = false, length = 100)
    private String nom;

    @Column(nullable = false, length = 100)
    private String ville;

    @Column(nullable = false, length = 200)
    private String adresse;

    @Column(nullable = false, length = 20)
    private String telephone;

    // Une agence possède plusieurs employés
    @OneToMany(mappedBy = "agence")
    @JsonIgnoreProperties("agence")
    private List<Employe> employes = new ArrayList<>();

    // Une agence possède plusieurs véhicules
    @OneToMany(mappedBy = "agence")
    @JsonIgnoreProperties("agence")
    private List<Vehicule> vehicules = new ArrayList<>();







    public Long getIdAgence() {
        return idAgence;
    }

    public String getNom() {
        return nom;
    }

    public String getVille() {
        return ville;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    public List<Employe> getEmployes() {
        return employes;
    }

    public List<Vehicule> getVehicules() {
        return vehicules;
    }


    // =========================
    // Setters
    // =========================

    public void setIdAgence(Long idAgence) {
        this.idAgence = idAgence;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setEmployes(List<Employe> employes) {
        this.employes = employes;
    }

    public void setVehicules(List<Vehicule> vehicules) {
        this.vehicules = vehicules;
    }
}
