package com.jd.academia.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jd.academia.dto.aulaFuncionario.AulaFuncionarioCreateDTO;
import com.jd.academia.dto.aulaFuncionario.AulaFuncionarioResponseDTO;
import com.jd.academia.dto.aulaFuncionario.AulaFuncionarioUpdateDTO;
import com.jd.academia.exeption.BusinessException;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.Aula;
import com.jd.academia.model.AulaFuncionario;
import com.jd.academia.model.Funcionario;
import com.jd.academia.repository.AulaFuncionarioRepository;
import com.jd.academia.repository.AulaRepository;
import com.jd.academia.repository.FuncionarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AulaFuncionarioService {

    private final AulaFuncionarioRepository repository;

    private final AulaRepository aulaRepository;

    private final FuncionarioRepository funcionarioRepository;

    public AulaFuncionarioResponseDTO cadastrar(AulaFuncionarioCreateDTO dto) {

        Aula aula = aulaRepository.findById(dto.aulaId())
        .orElseThrow(() -> new ResourceNotFoundException("Aula não encontrada."));

        Funcionario funcionario = funcionarioRepository.findById(dto.funcionarioId())
        .orElseThrow(() -> new ResourceNotFoundException("Funcionário não encontrado."));

        validarDatas(dto.dataInicio(), dto.dataFim());

        AulaFuncionario aulaFuncionario = new AulaFuncionario();
        aulaFuncionario.setAula(aula);
        aulaFuncionario.setFuncionario(funcionario);
        aulaFuncionario.setDataInicio(dto.dataInicio());
        aulaFuncionario.setDataFim(dto.dataFim());
        aulaFuncionario.setResponsavel(dto.responsavel());
        AulaFuncionario salvo = repository.save(aulaFuncionario);

        return toResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public AulaFuncionarioResponseDTO buscarPorId(Long id) {

        AulaFuncionario aulaFuncionario = repository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Vinculação não encontrada."));

        return toResponseDTO(aulaFuncionario);
    }

    @Transactional(readOnly = true)
    public List<AulaFuncionarioResponseDTO>listarTodos() {

        return repository.findAll()
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    @Transactional(readOnly = true)
    public List<AulaFuncionarioResponseDTO>buscarPorAula(Integer aulaId) {

        return repository.findByAulaId(aulaId)
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }
    
    @Transactional(readOnly = true)
    public List<AulaFuncionarioResponseDTO>buscarPorFuncionario(Integer funcionarioId) {

        return repository.findByFuncionarioId(funcionarioId)
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    public AulaFuncionarioResponseDTO atualizar(Long id, AulaFuncionarioUpdateDTO dto) {

        AulaFuncionario aulaFuncionario = repository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Vinculação não encontrada."));

        validarDatas(dto.dataInicio(), dto.dataFim());
        aulaFuncionario.setDataInicio(dto.dataInicio());
        aulaFuncionario.setDataFim(dto.dataFim());
        aulaFuncionario.setResponsavel(dto.responsavel());

        return toResponseDTO(repository.save(aulaFuncionario));
    }

    public void remover(Long id) {

        if (!repository.existsById(id)) {
        throw new ResourceNotFoundException("Vinculação não encontrada.");
        }
        repository.deleteById(id);
    }

    private void validarDatas(LocalDate inicio, LocalDate fim) {

        if (inicio.isAfter(fim)) {
        throw new BusinessException("A data de início não pode ser posterior à data de fim.");
        }
    }

    private AulaFuncionarioResponseDTO toResponseDTO(AulaFuncionario entidade) {

        return new AulaFuncionarioResponseDTO(entidade.getId(),

        entidade.getAula().getId(),
        entidade.getAula().getNome(),
        entidade.getFuncionario().getId(),
        entidade.getFuncionario().getNome(),
        entidade.getDataInicio(),
        entidade.getDataFim(),
        entidade.getResponsavel());
    }
}

