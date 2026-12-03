package com.jd.academia.model;

import java.time.LocalTime;

import com.jd.academia.enums.DiaSemana;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
 
@Getter 
@Setter 
@Entity
@Table(name = "itinerarios")
public class Itinerario {

    @Id
    private String codigo;

    @ManyToOne
    @JoinColumn(name = "turma_id")
    private Turma turma;

    @Enumerated(EnumType.STRING)
    private DiaSemana diaSemana;

    private LocalTime horarioInicio;

    private LocalTime horarioFim;
}
