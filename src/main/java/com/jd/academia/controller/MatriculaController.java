package com.jd.academia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/matriculas")
@Tag(name = "Alunos", description = "Gerenciamento de matricula.")
public class MatriculaController {

    private final MatriculaService matriculaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Cadastrar matricula",
    description = "Cadastra matrícula nova para um aluno.")
    public MatriculaResponseDTO cadastrar(@RequestBody MatriculaCreateDTO dto) {

        return matriculaService.cadastrar(dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO','USER')")
    @Operation(summary = "Buscar todas as matrículas",
    description = "Busca uma lista de todas as matrículas cadastrados.")
    public List<MatriculaResponseDTO> listarTodas() {

        return matriculaService.listarTodas();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO','USER')")
    @Operation(summary = "buscar matrícula por id",
    description = "busca matrículas existente no sistema por seu nº identificador.")
    public MatriculaResponseDTO buscarPorId(@PathVariable Integer id) {

        return matriculaService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Atualizar matrícula por id",
    description = "Atualiza uma matrícula no sistema por seu nº identificador.")
    public MatriculaResponseDTO atualizarStatus(@PathVariable Integer id, @RequestBody MatriculaUpdateDTO dto) {

        return matriculaService.atualizarStatus(id, dto);
    }
}