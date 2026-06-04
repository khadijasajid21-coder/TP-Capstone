package com.example.service;

import com.example.model.Reservation;
import com.example.repository.ReservationRepository;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import java.time.LocalDateTime;
import java.util.List;

public class ReservationServiceImpl implements ReservationService {

    private final EntityManager em;
    private final ReservationRepository reservationRepository;

    public ReservationServiceImpl(
            EntityManager em,
            ReservationRepository reservationRepository) {

        this.em = em;
        this.reservationRepository = reservationRepository;
    }

    @Override
    public void save(Reservation reservation) {

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            reservationRepository.save(reservation);
            tx.commit();
        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;
        }
    }

    @Override
    public Reservation findById(Long id) {
        return reservationRepository.findById(id);
    }

    @Override
    public List<Reservation> findAll() {
        return reservationRepository.findAll();
    }

    @Override
    public Reservation update(Reservation reservation) {

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            Reservation result =
                    reservationRepository.update(reservation);
            tx.commit();
            return result;
        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;
        }
    }

    @Override
    public void delete(Long id) {

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            reservationRepository.delete(id);
            tx.commit();
        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;
        }
    }

    @Override
    public void cancelReservation(Long id) {

        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();

            Reservation reservation =
                    reservationRepository.findById(id);

            if (reservation != null) {
                reservation.setStatut(
                        Reservation.StatutReservation.ANNULEE);
            }

            tx.commit();

        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;
        }
    }

    @Override
    public List<Reservation> findBySalle(Long salleId) {

        return em.createQuery(
                        "SELECT r FROM Reservation r " +
                                "WHERE r.salle.id = :id",
                        Reservation.class)
                .setParameter("id", salleId)
                .getResultList();
    }

    @Override
    public List<Reservation> findByUtilisateur(Long utilisateurId) {

        return em.createQuery(
                        "SELECT r FROM Reservation r " +
                                "WHERE r.utilisateur.id = :id",
                        Reservation.class)
                .setParameter("id", utilisateurId)
                .getResultList();
    }

    @Override
    public List<Reservation> findBetweenDates(
            LocalDateTime debut,
            LocalDateTime fin) {

        return em.createQuery(
                        "SELECT r FROM Reservation r " +
                                "WHERE r.dateDebut >= :debut " +
                                "AND r.dateFin <= :fin",
                        Reservation.class)
                .setParameter("debut", debut)
                .setParameter("fin", fin)
                .getResultList();
    }
}