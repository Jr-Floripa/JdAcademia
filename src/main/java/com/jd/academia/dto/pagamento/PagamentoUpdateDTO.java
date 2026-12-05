package com.jd.academia.dto.pagamento;

import java.time.LocalDate;

import com.jd.academia.enums.StatusPagamento;

public record PagamentoUpdateDTO(

        LocalDate dataPagamento,
        StatusPagamento status

) {}
