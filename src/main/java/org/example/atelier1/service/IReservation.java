package org.example.atelier1.service;

import org.example.atelier1.domain.Reservation;

import java.util.List;

public interface IReservation {
    Reservation ADDRESERVATION(Reservation reservation);
    void DELETERESERVATION(Long IdReservation);
    Reservation MODIFYRESERVATION(Reservation reservation);
    Reservation VIEWRESERVATION(Long IdReservation);

    List<Reservation> VIEWALLRESERVATIONS();
}