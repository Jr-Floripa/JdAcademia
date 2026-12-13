package com.jd.academia.dto.turma;


public record TurmaCreateDTO(

        String nome,

        Integer capacidadeMaxima,

        Integer aulaId

) {}
