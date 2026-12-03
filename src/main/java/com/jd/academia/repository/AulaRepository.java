package com.jd.academia.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jd.academia.enums.Turno;
import com.jd.academia.model.Aula;

@Repository
public interface AulaRepository
        extends JpaRepository<Aula, Integer> {

    List<Aula> findByTurno(Turno turno);

    Optional<Aula> findByNome(String nome);
}