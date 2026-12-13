package com.jd.academia.dto.InscricaoTurma;

import java.time.LocalDate;

import com.jd.academia.enums.StatusInscricao;

public record InscricaoTurmaResponseDTO(

        Long id,
        Integer matriculaId,
        String nomeAluno,
        Integer turmaId,
        String nomeTurma,
        LocalDate dataInscricao,
        StatusInscricao status

) {}
