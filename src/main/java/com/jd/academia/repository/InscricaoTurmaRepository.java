package com.jd.academia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jd.academia.enums.StatusInscricao;
import com.jd.academia.model.InscricaoTurma;


@Repository
public interface InscricaoTurmaRepository
        extends JpaRepository<InscricaoTurma, Long> {

    List<InscricaoTurma> findByTurmaId(Integer turmaId);

    List<InscricaoTurma> findByMatriculaId(Integer matriculaId);

    List<InscricaoTurma> findByStatus(StatusInscricao status);
}
