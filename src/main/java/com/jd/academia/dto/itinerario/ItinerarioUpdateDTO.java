package com.jd.academia.dto.itinerario;

import java.time.LocalTime;

import com.jd.academia.enums.DiaSemana;

public record ItinerarioUpdateDTO(

        DiaSemana diaSemana,

        LocalTime horarioInicio,
        LocalTime horarioFim


) {}