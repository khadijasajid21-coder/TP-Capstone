package com.example.service;

import com.example.model.Equipement;
import com.example.model.Reservation;
import com.example.model.Salle;
import com.example.repository.SalleRepository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class SalleServiceImpl implements SalleService {
    private final EntityManagerFactory emf;

    private final SalleRepository salleRepository;

    public SalleServiceImpl(EntityManagerFactory em, SalleRepository salleRepository) {
        this.emf = em;
        this.salleRepository = salleRepository;
    }

    @Override
    public void save(Salle salle) {

        EntityTransaction tx = emf.createEntityManager().getTransaction();

        try {
            tx.begin();

            salleRepository.save(salle);

            tx.commit();
        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;
        }
    }

    @Override
    public Salle findById(Long id) {
        return salleRepository.findById(id);
    }

    @Override
    public List<Salle> findAll() {
        return salleRepository.findAll();
    }

    @Override
    public void delete(Long id) {

        EntityTransaction tx = emf.createEntityManager().getTransaction();

        try {
            tx.begin();

            salleRepository.delete(id);

            tx.commit();
        } catch (Exception e) {

            if (tx.isActive()) {
                tx.rollback();
            }

            throw e;
        }
    }


    public List<Salle> searchRooms( Map<String, Object> criteres) {
        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                            "SELECT s FROM Salle s " +
                                    "WHERE LOWER(s.nom) LIKE LOWER(:critere) " +
                                    "OR LOWER(s.batiment) LIKE LOWER(:critere) " +
                                    "OR LOWER(s.numero) LIKE LOWER(:critere)",
                            Salle.class)
                    .setParameter("critere", "%" + criteres + "%")
                    .getResultList();
        } finally {
            em.close();
        }
    }
    public int getTotalPages(int pageSize) {
        EntityManager em = emf.createEntityManager();

        try {
            Long totalSalles = em.createQuery(
                            "SELECT COUNT(s) FROM Salle s",
                            Long.class)
                    .getSingleResult();

            return (int) Math.ceil((double) totalSalles / pageSize);

        } finally {
            em.close();
        }
    }
    public long countRooms() {
        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                            "SELECT COUNT(s) FROM Salle s",
                            Long.class)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }
    public List<Salle> getPaginatedRooms(int page, int pageSize) {
        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                            "SELECT s FROM Salle s ORDER BY s.id",
                            Salle.class)
                    .setFirstResult((page - 1) * pageSize)
                    .setMaxResults(pageSize)
                    .getResultList();

        } finally {
            em.close();
        }
    }
    public List<Salle> findAvailableRooms(LocalDateTime debut,
                                          LocalDateTime fin) {

        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                            "SELECT s FROM Salle s " +
                                    "WHERE s.id NOT IN (" +
                                    "   SELECT r.salle.id " +
                                    "   FROM Reservation r " +
                                    "   WHERE r.statut <> :annulee " +
                                    "   AND r.dateDebut < :fin " +
                                    "   AND r.dateFin > :debut" +
                                    ")",
                            Salle.class)
                    .setParameter(
                            "annulee",
                            Reservation.StatutReservation.ANNULEE)
                    .setParameter("debut", debut)
                    .setParameter("fin", fin)
                    .getResultList();

        } finally {
            em.close();
        }
    }
    public void addEquipement(Equipement equipement) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        try {
            tx.begin();
            em.persist(equipement);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) {
                tx.rollback();
            }
            throw e;
        } finally {
            em.close();
        }
    }

}