package com.jd.academia.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jd.academia.dto.turma.TurmaCreateDTO;
import com.jd.academia.dto.turma.TurmaResponseDTO;
import com.jd.academia.dto.turma.TurmaUpdateDTO;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.Aula;
import com.jd.academia.model.Turma;
import com.jd.academia.repository.AulaRepository;
import com.jd.academia.repository.TurmaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class TurmaService {

    private final TurmaRepository turmaRepository;

    private final AulaRepository aulaRepository;

    public TurmaResponseDTO cadastrar(TurmaCreateDTO dto) {

        Aula aula = aulaRepository
        .findById(dto.aulaId())
        .orElseThrow(() -> new ResourceNotFoundException("Aula não encontrada."));

        Turma turma = new Turma();
        turma.setNome(dto.nome());
        turma.setCapacidadeMaxima(dto.capacidadeMaxima());
        turma.setVagasDisponiveis(dto.capacidadeMaxima());
        turma.setAula(aula);
        Turma salva =turmaRepository.save(turma);

        return toResponseDTO(salva);
    }

    @Transactional(readOnly = true)
    public TurmaResponseDTO buscarPorId(Integer id) {

        Turma turma =turmaRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada."));

        return toResponseDTO(turma);
    }

    @Transactional(readOnly = true)
    public List<TurmaResponseDTO> listarTodas() {

        return turmaRepository.findAll()
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    @Transactional(readOnly = true)
    public List<TurmaResponseDTO> buscarPorAula(Integer aulaId) {

        return turmaRepository.findByAulaId(aulaId)
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    @Transactional(readOnly = true)
    public List<TurmaResponseDTO> listarComVagas() {

        return turmaRepository.findByVagasDisponiveisGreaterThan(0)
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    public TurmaResponseDTO atualizar(Integer id,TurmaUpdateDTO dto) {

        Turma turma =turmaRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada."));
        turma.setNome(dto.nome());
        turma.setCapacidadeMaxima(dto.capacidadeMaxima());

        return toResponseDTO(turmaRepository.save(turma));
    }

    public void remover(Integer id) {

        if (!turmaRepository.existsById(id)) {

            throw new ResourceNotFoundException("Turma não encontrada.");
        }
        turmaRepository.deleteById(id);
    }

    private TurmaResponseDTO toResponseDTO(Turma turma) {

        return new TurmaResponseDTO(
            turma.getId(),
            turma.getNome(),
            turma.getCapacidadeMaxima(),
            turma.getVagasDisponiveis(),
            turma.getAula().getId(),
            turma.getAula().getNome()
        );
    }
}

