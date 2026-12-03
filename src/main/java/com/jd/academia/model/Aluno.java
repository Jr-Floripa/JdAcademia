package com.jd.academia.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "alunos")
@Getter
@Setter
public class Aluno extends Pessoa {

    private String passwordHash;

    @OneToMany(mappedBy = "aluno")
    private List<Matricula> matriculas;
}