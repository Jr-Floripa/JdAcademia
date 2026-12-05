package com.jd.academia.dto.funcionario;

public record FuncionarioCreateDTO(

        String cpf,
        String nome,
        String email,
        String endereco,
        String telefone,
        String password,
        String profissao,
        String categoria

) {}
