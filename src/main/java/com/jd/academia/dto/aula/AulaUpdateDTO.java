package com.jd.academia.dto.aula;

import com.jd.academia.enums.Turno;

public record AulaUpdateDTO(
 
        String nome,
        Turno turno

) {}

