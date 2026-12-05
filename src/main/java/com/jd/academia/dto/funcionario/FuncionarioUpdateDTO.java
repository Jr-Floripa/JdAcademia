package com.jd.academia.dto.funcionario;

public record FuncionarioUpdateDTO(

        String nome,
        String email,
        String endereco,
        String telefone,
        String profissao,
        String categoria

) {}
