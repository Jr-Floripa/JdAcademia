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

import com.jd.academia.dto.aula.AulaCreateDTO;
import com.jd.academia.dto.aula.AulaResponseDTO;
import com.jd.academia.dto.aula.AulaUpdateDTO;
import com.jd.academia.enums.Turno;
import com.jd.academia.service.AulaService;


import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/aulas")
@RequiredArgsConstructor
public class AulaController {

    private final AulaService aulaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AulaResponseDTO cadastrar(@RequestBody AulaCreateDTO dto) {

        return aulaService.cadastrar(dto);
    }

    @GetMapping
    public List<AulaResponseDTO> listarTodas() {

        return aulaService.listarTodas();
    }

    @GetMapping("/{id}")
    public AulaResponseDTO buscarPorId(@PathVariable Integer id) {

        return aulaService.buscarPorId(id);
    }

    @GetMapping("/turno/{turno}")
    public List<AulaResponseDTO> buscarPorTurno(@PathVariable Turno turno) {

        return aulaService.buscarPorTurno(turno);
    }

    @PutMapping("/{id}")
    public AulaResponseDTO atualizar(@PathVariable Integer id, @RequestBody AulaUpdateDTO dto) {

        return aulaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Integer id) {

        aulaService.remover(id);
    }

}
