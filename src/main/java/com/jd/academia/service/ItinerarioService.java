package com.jd.academia.service;

import java.time.LocalTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jd.academia.dto.itinerario.ItinerarioCreateDTO;
import com.jd.academia.dto.itinerario.ItinerarioResponseDTO;
import com.jd.academia.dto.itinerario.ItinerarioUpdateDTO;
import com.jd.academia.enums.DiaSemana;
import com.jd.academia.exeption.BusinessException;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.Itinerario;
import com.jd.academia.model.Turma;
import com.jd.academia.repository.ItinerarioRepository;
import com.jd.academia.repository.TurmaRepository;


import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ItinerarioService {

    private final ItinerarioRepository itinerarioRepository;

    private final TurmaRepository turmaRepository;

    public ItinerarioResponseDTO cadastrar(ItinerarioCreateDTO dto) {

        Turma turma = turmaRepository.findById(dto.turmaId())
        .orElseThrow(() -> new ResourceNotFoundException("Turma não encontrada."));

        validarHorario(dto.horarioInicio(), dto.horarioFim());

        Itinerario itinerario = new Itinerario();
        itinerario.setCodigo(dto.codigo());
        itinerario.setTurma(turma);
        itinerario.setDiaSemana(dto.diaSemana());
        itinerario.setHorarioInicio(dto.horarioInicio());
        itinerario.setHorarioFim(dto.horarioFim());

        Itinerario salvo = itinerarioRepository.save(itinerario);

        return toResponseDTO(salvo);
    }

    @Transactional(readOnly = true)
    public ItinerarioResponseDTO buscarPorCodigo(String codigo) {

        Itinerario itinerario =itinerarioRepository.findById(codigo)
        .orElseThrow(() -> new ResourceNotFoundException("Itinerário não encontrado."));

        return toResponseDTO(itinerario);
    }

    @Transactional(readOnly = true)
    public List<ItinerarioResponseDTO> listarTodos() {

        return itinerarioRepository.findAll()
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    @Transactional(readOnly = true)
    public List<ItinerarioResponseDTO> buscarPorDiaSemana(DiaSemana diaSemana) {

        return itinerarioRepository
        .findByDiaSemana(diaSemana)
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    public ItinerarioResponseDTO atualizar(String codigo, ItinerarioUpdateDTO dto) {

        Itinerario itinerario = itinerarioRepository.findById(codigo)
        .orElseThrow(() -> new ResourceNotFoundException("Itinerário não encontrado."));

        validarHorario(dto.horarioInicio(), dto.horarioFim());
        itinerario.setDiaSemana(dto.diaSemana());
        itinerario.setHorarioInicio(dto.horarioInicio());
        itinerario.setHorarioFim(dto.horarioFim());

        return toResponseDTO(
                itinerarioRepository.save(itinerario)
        );
    }

    public void remover(String codigo) {

        if (!itinerarioRepository.existsById(codigo)) {

            throw new ResourceNotFoundException(
                    "Itinerário não encontrado."
            );
        }
        itinerarioRepository.deleteById(codigo);
    }

    private void validarHorario(LocalTime inicio, LocalTime fim) {

        if (inicio.isAfter(fim)) {

            throw new BusinessException("O horário de início não pode ser posterior ao horário de fim.");
        }
    }

    private ItinerarioResponseDTO toResponseDTO(
        Itinerario itinerario) {

        return new ItinerarioResponseDTO(

            itinerario.getCodigo(),
            itinerario.getTurma().getId(),
            itinerario.getTurma().getNome(),
            itinerario.getDiaSemana(),
            itinerario.getHorarioInicio(),
            itinerario.getHorarioFim()
        );
    }
}