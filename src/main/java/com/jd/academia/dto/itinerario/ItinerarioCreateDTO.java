package com.jd.academia.dto.itinerario;

import java.time.LocalTime;

import com.jd.academia.enums.DiaSemana;

import jakarta.validation.constraints.NotBlank;

public record ItinerarioCreateDTO(

        @NotBlank (message = "Insira o codigo da aula.")
        String codigo,
        Integer turmaId,

        DiaSemana diaSemana,
        
        LocalTime horarioInicio,
        LocalTime horarioFim

) {}
