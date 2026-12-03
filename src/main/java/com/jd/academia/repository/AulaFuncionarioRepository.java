package com.jd.academia.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jd.academia.model.AulaFuncionario;

@Repository
public interface AulaFuncionarioRepository
        extends JpaRepository<AulaFuncionario, Long> {

    List<AulaFuncionario> findByFuncionarioId(Integer funcionarioId);

    List<AulaFuncionario> findByAulaId(Integer aulaId);
}

