package com.jd.academia.dto.aluno;


public record AlunoCreateDTO(
        String cpf,
        String nome,
        String email,
        String endereco,
        String telefone,
        String password
) {}