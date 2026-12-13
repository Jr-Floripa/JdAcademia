package com.jd.academia.dto.funcionario;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record FuncionarioCreateDTO(

        @NotBlank (message = "Cpf é campo obrigatório")
        String cpf,

        @NotBlank (message = "nome é campo obrigatório")
        String nome,

        @Email (message = "insira um email válido!")
        @NotBlank (message = "E-mail é campo obrigatório")
        String email,

        @NotBlank (message = "Endereço é obrigatório")
        String endereco,

        @NotBlank (message = "Telefone é obrigatório")
        String telefone,

        @NotBlank (message = "senha invalida!")
        @Size (message = "A senha deve ter no minimo 6 caracteres")
        String password,

        @NotBlank (message = "Preencha o campo profissão")
        String profissao,

        @NotBlank (message = "insira uma categoria")
        String categoria

) {}
