package com.jd.academia.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jd.academia.dto.InscricaoTurma.InscricaoTurmaCreateDTO;
import com.jd.academia.dto.InscricaoTurma.InscricaoTurmaResponseDTO;
import com.jd.academia.dto.InscricaoTurma.InscricaoTurmaUpdateDTO;
import com.jd.academia.enums.StatusInscricao;
import com.jd.academia.enums.StatusMatricula;
import com.jd.academia.exeption.BusinessException;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.InscricaoTurma;
import com.jd.academia.model.Matricula;
import com.jd.academia.model.Turma;
import com.jd.academia.repository.InscricaoTurmaRepository;
import com.jd.academia.repository.MatriculaRepository;
import com.jd.academia.repository.TurmaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class InscricaoTurmaService {

    private final InscricaoTurmaRepository repository;

    private final MatriculaRepository matriculaRepository;

    private final TurmaRepository turmaRepository;

    public InscricaoTurmaResponseDTO cadastrar(InscricaoTurmaCreateDTO dto) {

        Matricula matricula = matriculaRepository.findById(dto.matriculaId())
        .orElseThrow(() ->new ResourceNotFoundException( "Matrícula não encontrada."));

        Turma turma = turmaRepository.findById(dto.turmaId())
        .orElseThrow(() ->new ResourceNotFoundException("Turma não encontrada."));

        if (matricula.getStatus()!= StatusMatricula.ATIVA) {
            throw new BusinessException("A matrícula deve estar ativa.");
        }

        if (turma.getVagasDisponiveis() <= 0) {
            throw new BusinessException("Turma sem vagas disponíveis.");
        }

        if (turma.getVagasDisponiveis() <= 0) {
            throw new BusinessException("Turma sem vagas disponíveis.");
        }

        InscricaoTurma inscricao = new InscricaoTurma();
        inscricao.setMatricula(matricula);
        inscricao.setTurma(turma);
        inscricao.setDataInscricao(LocalDate.now());
        inscricao.setStatus(StatusInscricao.ATIVA);
        turma.setVagasDisponiveis(turma.getVagasDisponiveis() - 1);
        turmaRepository.save(turma);
        InscricaoTurma salva = repository.save(inscricao);

        return toResponseDTO(salva);
    }
    
    @Transactional(readOnly = true)
    public InscricaoTurmaResponseDTO buscarPorId(Long id) {

        InscricaoTurma inscricao = repository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Inscrição não encontrada."));

        return toResponseDTO(inscricao);
    }

    @Transactional(readOnly = true)
    public List<InscricaoTurmaResponseDTO> listarTodas() {

        return repository.findAll()
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    @Transactional(readOnly = true)
    public List<InscricaoTurmaResponseDTO> buscarPorTurma(Integer turmaId) {

        return repository.findByTurmaId(turmaId)
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    @Transactional(readOnly = true)
    public List<InscricaoTurmaResponseDTO>buscarPorMatricula(Integer matriculaId) {

        return repository.findByMatriculaId(matriculaId)
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    public InscricaoTurmaResponseDTO atualizar(Long id,InscricaoTurmaUpdateDTO dto) {

        InscricaoTurma inscricao =repository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Inscrição não encontrada."));
        inscricao.setStatus(dto.status());

        return toResponseDTO(repository.save(inscricao));
    }

    public void remover(Long id) {

        InscricaoTurma inscricao =repository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Inscrição não encontrada."));

        Turma turma = inscricao.getTurma();
        turma.setVagasDisponiveis(turma.getVagasDisponiveis() + 1);
        turmaRepository.save(turma);

        repository.delete(inscricao);
    }

    private InscricaoTurmaResponseDTO toResponseDTO(InscricaoTurma inscricao) {

        return new InscricaoTurmaResponseDTO(
            inscricao.getId(),
            inscricao.getMatricula().getId(),
            inscricao.getMatricula().getAluno().getNome(),
            inscricao.getTurma().getId(),
            inscricao.getTurma().getNome(),
            inscricao.getDataInscricao(),
            inscricao.getStatus()
        );
    }

}