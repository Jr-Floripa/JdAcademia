package com.jd.academia.dto.pagamento;

import java.time.LocalDate;

import com.jd.academia.enums.StatusPagamento;

import jakarta.validation.constraints.NotBlank;

public record PagamentoUpdateDTO(

        @NotBlank (message = "aguardando pagamento.")
        LocalDate dataPagamento,

        @NotBlank (message = "Verifique o status do seu pagamento.")
        StatusPagamento status

) {}
