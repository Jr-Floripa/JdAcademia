package com.jd.academia.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "funcionarios")
@Getter
@Setter
public class Funcionario extends Pessoa {

    private String passwordHash;

    private String profissao;

    private String categoria;

    @OneToMany(mappedBy = "funcionario")
    private List<AulaFuncionario> aulas;
}