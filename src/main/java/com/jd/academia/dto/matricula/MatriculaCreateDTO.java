package com.jd.academia.dto.matricula;

import com.jd.academia.enums.Plano;

public record MatriculaCreateDTO(

        Integer alunoId,

        Plano plano

) {}
