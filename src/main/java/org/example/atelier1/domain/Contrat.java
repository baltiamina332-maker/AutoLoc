package org.example.atelier1.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "contrat")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContrat;

    @Column(nullable = false)
    private LocalDate dateSignature;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal montantTotal;

    @Column(nullable = false)
    private boolean valide;

    @OneToOne(mappedBy = "contrat")
    private Reservation reservation;

    @OneToMany(
            mappedBy = "contrat",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Paiement> paiements = new ArrayList<>();

    public Long getIdContrat() {
        return idContrat;
    }

    public LocalDate getDateSignature() {
        return dateSignature;
    }

    public BigDecimal getMontantTotal() {
        return montantTotal;
    }

    public boolean isValide() {
        return valide;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public List<Paiement> getPaiements() {
        return paiements;
    }

    public void setIdContrat(Long idContrat) {
        this.idContrat = idContrat;
    }

    public void setDateSignature(LocalDate dateSignature) {
        this.dateSignature = dateSignature;
    }

    public void setMontantTotal(BigDecimal montantTotal) {
        this.montantTotal = montantTotal;
    }

    public void setValide(boolean valide) {
        this.valide = valide;
    }

    public void setReservation(Reservation reservation) {
        this.reservation = reservation;
    }

    public void setPaiements(List<Paiement> paiements) {
        this.paiements = paiements;
    }
}
