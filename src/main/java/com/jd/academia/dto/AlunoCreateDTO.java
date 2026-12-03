package com.jd.academia.dto;


public record AlunoCreateDTO(
        String cpf,
        String nome,
        String email,
        String endereco,
        String telefone,
        String password
) {
        
}