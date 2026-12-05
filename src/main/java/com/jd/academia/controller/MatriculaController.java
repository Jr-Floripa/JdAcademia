package com.jd.academia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jd.academia.dto.matricula.MatriculaCreateDTO;
import com.jd.academia.dto.matricula.MatriculaResponseDTO;
import com.jd.academia.dto.matricula.MatriculaUpdateDTO;
import com.jd.academia.service.MatriculaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/matriculas")
@RequiredArgsConstructor
public class MatriculaController {

    private final MatriculaService matriculaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatriculaResponseDTO cadastrar(@RequestBody MatriculaCreateDTO dto) {

        return matriculaService.cadastrar(dto);
    }

    @GetMapping
    public List<MatriculaResponseDTO> listarTodas() {

        return matriculaService.listarTodas();
    }

    @GetMapping("/{id}")
    public MatriculaResponseDTO buscarPorId(@PathVariable Integer id) {

        return matriculaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public MatriculaResponseDTO atualizarStatus(@PathVariable Integer id, @RequestBody MatriculaUpdateDTO dto) {

        return matriculaService.atualizarStatus(id, dto);
    }
}