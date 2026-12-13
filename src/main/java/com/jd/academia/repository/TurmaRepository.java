package com.jd.academia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jd.academia.model.Turma;

public interface TurmaRepository
        extends JpaRepository<Turma, Integer> {

    List<Turma> findByAulaId(Integer aulaId);

    List<Turma> findByVagasDisponiveisGreaterThan(Integer vagas);
}
