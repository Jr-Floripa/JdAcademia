package com.jd.academia.dto.aulaFuncionario;

import java.time.LocalDate;

public record AulaFuncionarioCreateDTO(

        
        Integer aulaId,
        Integer funcionarioId,
  
        LocalDate dataInicio,
        LocalDate dataFim,

        Boolean responsavel

) {}