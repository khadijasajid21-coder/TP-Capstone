package com.example.repository;

import com.example.model.Salle;

import javax.persistence.EntityManager;
import java.util.List;

public class SalleRepositoryImpl implements SalleRepository {

    private final EntityManager em;

    public SalleRepositoryImpl(EntityManager em) {
        this.em = em;
    }

    @Override
    public void save(Salle salle) {
        em.persist(salle);
    }

    @Override
    public Salle findById(Long id) {
        return em.find(Salle.class, id);
    }

    @Override
    public List<Salle> findAll() {
        return em.createQuery(
                "SELECT s FROM Salle s",
                Salle.class
        ).getResultList();
    }

    @Override
    public Salle update(Salle salle) {
        return em.merge(salle);
    }

    @Override
    public void delete(Long id) {
        Salle salle = findById(id);

        if (salle != null) {
            em.remove(salle);
        }
    }
}