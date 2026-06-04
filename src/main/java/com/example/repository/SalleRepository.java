package com.example.repository;

import com.example.model.Salle;
import java.util.List;

public interface SalleRepository {

    void save(Salle salle);

    Salle findById(Long id);

    List<Salle> findAll();

    Salle update(Salle salle);

    void delete(Long id);
}