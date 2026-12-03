package com.jd.academia.dto;

import com.jd.academia.enums.Perfil;

public record AlunoResponseDTO(

        Integer id,
        String cpf,
        String nome,
        String email,
        String endereco,
        String telefone,
        Perfil perfil

) {}