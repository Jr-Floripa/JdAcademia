package com.jd.academia.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jd.academia.dto.aula.AulaCreateDTO;
import com.jd.academia.dto.aula.AulaResponseDTO;
import com.jd.academia.dto.aula.AulaUpdateDTO;
import com.jd.academia.enums.Turno;
import com.jd.academia.exeption.DuplicateResourceException;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.Aula;
import com.jd.academia.repository.AulaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AulaService {

    private final AulaRepository aulaRepository;

    public AulaResponseDTO cadastrar(AulaCreateDTO dto) {

        if (aulaRepository.findByNome(dto.nome()).isPresent()) {

            throw new DuplicateResourceException("Já existe uma aula com esse nome.");
        }

        Aula aula = new Aula();
        aula.setNome(dto.nome());
        aula.setTurno(dto.turno());
        Aula salva = aulaRepository.save(aula);

        return toResponseDTO(salva);
    }

    @Transactional(readOnly = true)
    public List<AulaResponseDTO> listarTodas() {

        return aulaRepository.findAll()
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    @Transactional(readOnly = true)
    public AulaResponseDTO buscarPorId(Integer id) {

        Aula aula = aulaRepository.findById(id)
        .orElseThrow(() ->new ResourceNotFoundException( "Aula não encontrada."));

        return toResponseDTO(aula);
    }

    @Transactional(readOnly = true)
    public List<AulaResponseDTO> buscarPorTurno(Turno turno) {

        return aulaRepository.findByTurno(turno)
        .stream()
        .map(this::toResponseDTO)
        .toList();
    }

    public AulaResponseDTO atualizar(Integer id,AulaUpdateDTO dto) {

        Aula aula = aulaRepository.findById(id)
        .orElseThrow(() ->new ResourceNotFoundException("Aula não encontrada."));
        aula.setNome(dto.nome());
        aula.setTurno(dto.turno());

        return toResponseDTO(aulaRepository.save(aula));
    }

    public void remover(Integer id) {

        if (!aulaRepository.existsById(id)) {

            throw new ResourceNotFoundException("Aula não encontrada.");
        }
        aulaRepository.deleteById(id);
    }

    private AulaResponseDTO toResponseDTO( Aula aula) {

        return new AulaResponseDTO(
            aula.getId(),
            aula.getNome(),
            aula.getTurno()
        );
    }
}
