package com.jd.academia.service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jd.academia.dto.pagamento.PagamentoCreateDTO;
import com.jd.academia.dto.pagamento.PagamentoResponseDTO;
import com.jd.academia.dto.pagamento.PagamentoUpdateDTO;
import com.jd.academia.enums.StatusPagamento;
import com.jd.academia.exeption.BusinessException;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.Matricula;
import com.jd.academia.model.Pagamento;
import com.jd.academia.repository.MatriculaRepository;
import com.jd.academia.repository.PagamentoRepository;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PagamentoService {

    private final PagamentoRepository pagamentoRepository;

    private final MatriculaRepository matriculaRepository;

    public PagamentoResponseDTO cadastrar(PagamentoCreateDTO dto) {

        Matricula matricula = matriculaRepository.findById(dto.matriculaId())
        .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada."));
        Pagamento pagamento = new Pagamento();
        pagamento.setMatricula(matricula);
        pagamento.setDataVencimento(dto.dataVencimento());
        pagamento.setStatus(StatusPagamento.PENDENTE);
        pagamento.setDataPagamento(null);
        Pagamento salvo = pagamentoRepository.save(pagamento);

        return toResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public PagamentoResponseDTO buscarPorId(UUID id) {

        Pagamento pagamento = pagamentoRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException( "Pagamento não encontrado."));
        atualizarStatusAtrasado(pagamento);

        return toResponseDTO(pagamento);
    }

    @Transactional(readOnly = true)
    public List<PagamentoResponseDTO> listarTodos() {

        return pagamentoRepository.findAll()
        .stream()
        .peek(this::atualizarStatusAtrasado)
        .map(this::toResponseDTO)
        .toList();
    }


    public PagamentoResponseDTO atualizar(UUID id,PagamentoUpdateDTO dto) {

        Pagamento pagamento = pagamentoRepository.findById(id)
        .orElseThrow(() ->new ResourceNotFoundException("Pagamento não encontrado."));

        if (dto.status() == StatusPagamento.PAGO && dto.dataPagamento() == null) {

            throw new BusinessException("Informe a data do pagamento.");
        }

        pagamento.setStatus(dto.status());
        pagamento.setDataPagamento(dto.dataPagamento());

        return toResponseDTO(pagamentoRepository.save(pagamento));
    }

    public void remover(UUID id) {

        if (!pagamentoRepository.existsById(id)) {

            throw new ResourceNotFoundException("Pagamento não encontrado.");
        }
        pagamentoRepository.deleteById(id);
    }

    private void atualizarStatusAtrasado(Pagamento pagamento) {

        if (pagamento.getStatus() == StatusPagamento.PENDENTE
            && pagamento.getDataVencimento().isBefore(LocalDate.now())) {
            pagamento.setStatus(StatusPagamento.ATRASADO);
            pagamentoRepository.save(pagamento);
        }
    }

    private PagamentoResponseDTO toResponseDTO(Pagamento pagamento) {
        return new PagamentoResponseDTO(

            pagamento.getId(),
            pagamento.getMatricula().getId(),
            pagamento.getMatricula().getAluno().getNome(),
            pagamento.getDataVencimento(),
            pagamento.getDataPagamento(),
            pagamento.getStatus()
        );
    }
}
