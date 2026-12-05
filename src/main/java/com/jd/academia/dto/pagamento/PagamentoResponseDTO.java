package com.jd.academia.dto.pagamento;

import java.time.LocalDate;
import java.util.UUID;

import com.jd.academia.enums.StatusPagamento;

public record PagamentoResponseDTO(

        UUID id,
        Integer matriculaId,
        String nomeAluno,
        LocalDate dataVencimento,
        LocalDate dataPagamento,
        StatusPagamento status

) {}
