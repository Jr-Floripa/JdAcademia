package com.jd.academia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jd.academia.enums.DiaSemana;
import com.jd.academia.model.Itinerario;


@Repository
public interface ItinerarioRepository
        extends JpaRepository<Itinerario, String> {

    List<Itinerario> findByDiaSemana(DiaSemana diaSemana);
}
