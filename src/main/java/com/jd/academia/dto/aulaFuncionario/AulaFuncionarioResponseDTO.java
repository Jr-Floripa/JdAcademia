package com.jd.academia.dto.aulaFuncionario;

import java.time.LocalDate;

public record AulaFuncionarioResponseDTO(

        Long id,

        Integer aulaId,
        String nomeAula,

        Integer funcionarioId,
        String nomeFuncionario,

        LocalDate dataInicio,
        LocalDate dataFim,

        Boolean responsavel

) {}