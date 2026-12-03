package com.jd.academia.model;

import java.time.LocalDate;
import java.util.List;

import com.jd.academia.enums.Plano;
import com.jd.academia.enums.StatusMatricula;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@Table(name = "matriculas")
public class Matricula {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "aluno_id")
    private Aluno aluno;

    @Enumerated(EnumType.STRING)
    private Plano plano;

    private LocalDate dataMatricula;

    private LocalDate dataExpiracao;

    @Enumerated(EnumType.STRING)
    private StatusMatricula status;

    @OneToMany(mappedBy = "matricula")
    private List<Pagamento> pagamentos;

    @OneToMany(mappedBy = "matricula")
    private List<InscricaoTurma> inscricoes;
}
