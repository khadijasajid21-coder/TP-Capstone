package com.example.repository;

import com.example.model.Reservation;
import java.util.List;

public interface ReservationRepository {

    void save(Reservation reservation);

    Reservation findById(Long id);

    List<Reservation> findAll();

    Reservation update(Reservation reservation);

    void delete(Long id);
}