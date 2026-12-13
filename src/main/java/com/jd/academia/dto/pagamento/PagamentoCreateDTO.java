package com.jd.academia.dto.pagamento;

import java.time.LocalDate;

public record PagamentoCreateDTO(

        Integer matriculaId,

        LocalDate dataVencimento

) {}