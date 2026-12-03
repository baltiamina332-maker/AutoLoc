package org.example.atelier1.service;

import lombok.RequiredArgsConstructor;
import org.example.atelier1.domain.Reservation;
import org.example.atelier1.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationS implements IReservation {

    private final ReservationRepository rr;

    @Override
    public Reservation ADDRESERVATION(Reservation reservation) {
        return rr.save(reservation);
    }

    @Override
    @Transactional
    public void DELETERESERVATION(Long IdReservation) {
        Reservation r = rr.findById(IdReservation).orElse(null);
        if (r == null) {
            return;
        }
        if (r.getContrat() != null) {
            r.getContrat().setReservation(null);
        }
        rr.delete(r);
    }

    @Override
    public Reservation MODIFYRESERVATION(Reservation reservation) {
        return rr.save(reservation);
    }

    @Override
    public Reservation VIEWRESERVATION(Long IdReservation) {
        return rr.findById(IdReservation).orElse(null);
    }

    @Override
    public List<Reservation> VIEWALLRESERVATIONS() {
        return rr.findAll();
    }
}