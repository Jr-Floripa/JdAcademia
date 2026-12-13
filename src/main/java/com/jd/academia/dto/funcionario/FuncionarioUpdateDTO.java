package com.jd.academia.dto.funcionario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record FuncionarioUpdateDTO(

        @NotBlank (message = "nome é campo obrigatório")
        String nome,

        @Email (message = "insira um email válido!")
        @NotBlank (message = "E-mail é campo obrigatório")
        String email,

        @NotBlank (message = "Endereço é obrigatório")
        String endereco,

        @NotBlank (message = "Telefone é obrigatório")
        String telefone,

        @NotBlank (message = "Preencha o campo profissão")
        String profissao,

        @NotBlank (message = "insira uma categoria")
        String categoria

) {}
