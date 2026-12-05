package com.jd.academia.dto.aula;

import com.jd.academia.enums.Turno;

public record AulaResponseDTO(

        Integer id,
        String nome,
        Turno turno

) {}
