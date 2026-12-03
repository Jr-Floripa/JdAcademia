package com.jd.academia.dto;

public record FuncionarioCreateDTO(

        String cpf,
        String nome,
        String email,
        String endereco,
        String telefone,
        String password,
        String profissao,
        String categoria

) {
}
