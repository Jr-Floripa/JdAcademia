package com.jd.academia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jd.academia.dto.InscricaoTurma.InscricaoTurmaCreateDTO;
import com.jd.academia.dto.InscricaoTurma.InscricaoTurmaResponseDTO;
import com.jd.academia.dto.InscricaoTurma.InscricaoTurmaUpdateDTO;
import com.jd.academia.service.InscricaoTurmaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/inscricoes")
@Tag(name = "Inscrição-Turma", description = "Gerenciamento de vagas por turma.")
public class InscricaoTurmaController {

    private final InscricaoTurmaService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Cadastrar inscrição x turma",
    description = "Cria uma nova relação de matriculas por turma no sistema.")
    public InscricaoTurmaResponseDTO cadastrar(@RequestBody InscricaoTurmaCreateDTO dto) {

        return service.cadastrar(dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Listar matriculas por turma.",
    description = "Lista turma e matricula com relação já estabelecida.")
    public List<InscricaoTurmaResponseDTO>listarTodas() {

        return service.listarTodas();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar inscrição x turma por id",
    description = "Busca a relação entre inscrição turma pelo nº identificador no sistema.")
    public InscricaoTurmaResponseDTO buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @GetMapping("/turma/{turmaId}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar uma iscrição turma pela turma",
    description = "Busca a relação entre inscrição turma pelo nº identificador da turma no sistema.")
    public List<InscricaoTurmaResponseDTO>buscarPorTurma(@PathVariable Integer turmaId) {

        return service.buscarPorTurma(turmaId);
    }

    @GetMapping("/matricula/{matriculaId}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar uma iscrição turma pela matricula",
    description = "Busca a relação entre inscrição turma pelo nº identificador da matricula no sistema.")
    public List<InscricaoTurmaResponseDTO>buscarPorMatricula(@PathVariable Integer matriculaId) {

        return service.buscarPorMatricula(matriculaId);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Atualizar inscrição x turma",
    description = "Atualiza uma iscrição turma existente no sistema.")
    public InscricaoTurmaResponseDTO atualizar(@PathVariable Long id, @RequestBody InscricaoTurmaUpdateDTO dto) {

        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Apagar inscrição turma",
    description = "Apaga uma inscrição turma existente no sistema.")
    public void remover(@PathVariable Long id) {

        service.remover(id);
    }
}