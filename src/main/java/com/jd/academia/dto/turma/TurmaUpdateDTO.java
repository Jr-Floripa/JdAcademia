package com.jd.academia.dto.turma;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TurmaUpdateDTO(

        @NotBlank (message = "Insira um nome válido.")
        String nome,

        @Size ( max = 30)
        Integer capacidadeMaxima


) {}
