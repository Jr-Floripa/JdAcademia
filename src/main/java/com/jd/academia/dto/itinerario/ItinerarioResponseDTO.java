package com.jd.academia.dto.itinerario;

import java.time.LocalTime;

import com.jd.academia.enums.DiaSemana;

public record ItinerarioResponseDTO(

        String codigo,
        Integer turmaId,
        String nomeTurma,
        DiaSemana diaSemana,
        LocalTime horarioInicio,
        LocalTime horarioFim

) {}