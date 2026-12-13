package com.jd.academia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jd.academia.enums.StatusMatricula;
import com.jd.academia.model.Matricula;

public interface MatriculaRepository
        extends JpaRepository<Matricula, Integer> {

    List<Matricula> findByAlunoId(Integer alunoId);

    List<Matricula> findByStatus(StatusMatricula status);
}
