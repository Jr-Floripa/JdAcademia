package com.jd.academia.dto.turma;

public record TurmaResponseDTO(

        Integer id,
        String nome,
        Integer capacidadeMaxima,
        Integer vagasDisponiveis,
        Integer aulaId,
        String nomeAula

) {}
