package com.jd.academia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jd.academia.dto.turma.TurmaCreateDTO;
import com.jd.academia.dto.turma.TurmaResponseDTO;
import com.jd.academia.dto.turma.TurmaUpdateDTO;
import com.jd.academia.service.TurmaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/turmas")
@RequiredArgsConstructor
public class TurmaController {

    private final TurmaService turmaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TurmaResponseDTO cadastrar(@RequestBody TurmaCreateDTO dto) {

        return turmaService.cadastrar(dto);
    }

    @GetMapping
    public List<TurmaResponseDTO> listarTodas() {

        return turmaService.listarTodas();
    }

    @GetMapping("/{id}")
    public TurmaResponseDTO buscarPorId(@PathVariable Integer id) {

        return turmaService.buscarPorId(id);
    }

    @GetMapping("/aula/{aulaId}")
    public List<TurmaResponseDTO> buscarPorAula(@PathVariable Integer aulaId) {

        return turmaService.buscarPorAula(aulaId);
    }

    @GetMapping("/disponiveis")
    public List<TurmaResponseDTO> listarComVagas() {

        return turmaService.listarComVagas();
    }

    @PutMapping("/{id}")
    public TurmaResponseDTO atualizar(@PathVariable Integer id, @RequestBody TurmaUpdateDTO dto) {

        return turmaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Integer id) {

        turmaService.remover(id);
    }

}
