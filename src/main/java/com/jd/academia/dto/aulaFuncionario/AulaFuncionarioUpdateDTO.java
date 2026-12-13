package com.jd.academia.dto.aulaFuncionario;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public record AulaFuncionarioUpdateDTO(

        
        @NotBlank (message = "Insira uma data válida no formato DDMMYYYY!")
        LocalDate dataInicio,

        @NotBlank (message = "Insira uma data válida no formato DDMMYYYY!")
        LocalDate dataFim,

        Boolean responsavel

) {}
