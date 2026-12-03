package com.jd.academia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jd.academia.enums.StatusMatricula;
import com.jd.academia.model.Matricula;


@Repository
public interface MatriculaRepository
        extends JpaRepository<Matricula, Integer> {

    List<Matricula> findByAlunoId(Integer alunoId);

    List<Matricula> findByStatus(StatusMatricula status);
}
