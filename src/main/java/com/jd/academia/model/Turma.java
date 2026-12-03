package com.jd.academia.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter 
@Setter 
@Entity
@Table(name = "turmas")
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    private Integer capacidadeMaxima;

    private Integer vagasDisponiveis;

    @ManyToOne
    @JoinColumn(name = "aula_id")
    private Aula aula;
    
    @OneToMany(mappedBy = "turma")
    private List<Itinerario> itinerarios;

    @OneToMany(mappedBy = "turma")
    private List<InscricaoTurma> inscricoes;
}
