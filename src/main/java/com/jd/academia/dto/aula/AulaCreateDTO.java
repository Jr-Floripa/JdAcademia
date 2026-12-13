package com.jd.academia.dto.aula;

import com.jd.academia.enums.Turno;

public record AulaCreateDTO(
        
        String nome,
        Turno turno

) {}
