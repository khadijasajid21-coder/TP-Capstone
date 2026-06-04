package com.example.service;

import com.example.model.Salle;
import java.util.List;

public interface SalleService {

    void save(Salle salle);

    Salle findById(Long id);

    List<Salle> findAll();

    void delete(Long id);
}