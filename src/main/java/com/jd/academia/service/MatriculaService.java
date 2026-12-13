package com.jd.academia.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jd.academia.dto.matricula.MatriculaCreateDTO;
import com.jd.academia.dto.matricula.MatriculaResponseDTO;
import com.jd.academia.dto.matricula.MatriculaUpdateDTO;
import com.jd.academia.enums.Plano;
import com.jd.academia.enums.StatusMatricula;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.Aluno;
import com.jd.academia.model.Matricula;
import com.jd.academia.repository.AlunoRepository;
import com.jd.academia.repository.MatriculaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;

    private final AlunoRepository alunoRepository;

    public MatriculaResponseDTO cadastrar(MatriculaCreateDTO dto) {

        Aluno aluno = alunoRepository
        .findById(dto.alunoId())
        .orElseThrow(() ->new ResourceNotFoundException( "Aluno não encontrado."));

        Matricula matricula = new Matricula();
        matricula.setAluno(aluno);
        matricula.setPlano(dto.plano());
        LocalDate hoje = LocalDate.now();
        matricula.setDataMatricula(hoje);
        matricula.setStatus(StatusMatricula.ATIVA);
        matricula.setDataExpiracao(calcularExpiracao(hoje,dto.plano()));
        Matricula salva =matriculaRepository.save(matricula);

        return toResponseDTO(salva);
    }

    private LocalDate calcularExpiracao(LocalDate inicio,Plano plano) {

        return switch (plano) {

            case MENSAL ->
            inicio.plusMonths(1);

            case SEMESTRAL ->
            inicio.plusMonths(6);

            case ANUAL ->
            inicio.plusYears(1);
        };
    }

    @Transactional(readOnly = true)
    public MatriculaResponseDTO buscarPorId(Integer id) {

        Matricula matricula =matriculaRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada."));

        return toResponseDTO(matricula);
    }

    @Transactional(readOnly = true)
    public List<MatriculaResponseDTO> listarTodas() {

        return matriculaRepository.findAll()
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    public MatriculaResponseDTO atualizarStatus(Integer id,MatriculaUpdateDTO dto) {

        Matricula matricula = matriculaRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Matrícula não encontrada."));
        matricula.setStatus(dto.status());

        return toResponseDTO(matriculaRepository.save(matricula));
    }

    private MatriculaResponseDTO toResponseDTO(Matricula matricula) {

        return new MatriculaResponseDTO(

            matricula.getId(),
            matricula.getAluno().getId(),
            matricula.getAluno().getNome(),
            matricula.getPlano(),
            matricula.getDataMatricula(),
            matricula.getDataExpiracao(),
            matricula.getStatus()
        );
    }
}

