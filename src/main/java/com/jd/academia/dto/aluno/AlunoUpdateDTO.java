package com.jd.academia.dto.aluno;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AlunoUpdateDTO(

       @NotBlank(message = "Nome é obrigatório")
        String nome,

        @Email(message = "E-mail inválido")
        @NotBlank(message = "E-mail é obrigatório")
        String email,

        @NotBlank(message = "Endereço é obrigatório")
        String endereco,

        @NotBlank(message = "Telefone é obrigatório")
        String telefone
) {}
