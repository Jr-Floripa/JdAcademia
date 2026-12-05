package com.jd.academia.dto.matricula;

import java.time.LocalDate;

import com.jd.academia.enums.Plano;
import com.jd.academia.enums.StatusMatricula;

public record MatriculaResponseDTO(

        Integer id,
        Integer alunoId,
        String nomeAluno,
        Plano plano,
        LocalDate dataMatricula,
        LocalDate dataExpiracao,
        StatusMatricula status

) {}
