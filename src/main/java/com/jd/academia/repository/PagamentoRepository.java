package com.jd.academia.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jd.academia.enums.StatusPagamento;
import com.jd.academia.model.Pagamento;


@Repository
public interface PagamentoRepository
        extends JpaRepository<Pagamento, UUID> {

    List<Pagamento> findByStatus(StatusPagamento status);

    List<Pagamento> findByDataVencimentoBefore(LocalDate data);
}
