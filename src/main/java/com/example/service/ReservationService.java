package com.example.service;

import com.example.model.Reservation;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationService {

    void save(Reservation reservation);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Reservation reservation);

    void delete(Long id);

    void cancelReservation(Long id);

    List<Reservation> findBySalle(Long salleId);

    List<Reservation> findByUtilisateur(Long utilisateurId);

    List<Reservation> findBetweenDates(
            LocalDateTime debut,
            LocalDateTime fin);
}