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

import com.jd.academia.dto.turma.TurmaCreateDTO;
import com.jd.academia.dto.turma.TurmaResponseDTO;
import com.jd.academia.dto.turma.TurmaUpdateDTO;
import com.jd.academia.service.TurmaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/turmas")
@Tag(name = "Turmas", description = "Gerenciamento de Turmas.")
public class TurmaController {

    private final TurmaService turmaService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar turma",
    description = "Cria uma nova turma no sistema.")
    public TurmaResponseDTO cadastrar(@RequestBody TurmaCreateDTO dto) {

        return turmaService.cadastrar(dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Listar turmas",
    description = "Lista todas as turmas existentes no sistema.")
    public List<TurmaResponseDTO> listarTodas() {

        return turmaService.listarTodas();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar turma por id",
    description = "Busca uma turma especifica no sistema pelo nº identificador.")
    public TurmaResponseDTO buscarPorId(@PathVariable Integer id) {

        return turmaService.buscarPorId(id);
    }

    @GetMapping("/aula/{aulaId}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar turma por aula",
    description = "Busca turmas por uma aula especifica.")
    public List<TurmaResponseDTO> buscarPorAula(@PathVariable Integer aulaId) {

        return turmaService.buscarPorAula(aulaId);
    }

    @GetMapping("/disponiveis")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar turmas por disponibilidade",
    description = "Busca todas as turmas por vagas disponiveis no sistema.")
    public List<TurmaResponseDTO> listarComVagas() {

        return turmaService.listarComVagas();
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Atualizar turma",
    description = "Atualiza uma turma especifica no sistema.")
    public TurmaResponseDTO atualizar(@PathVariable Integer id, @RequestBody TurmaUpdateDTO dto) {

        return turmaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Excluir turma",
    description = "Apaga uma turma existente no sistema.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Integer id) {

        turmaService.remover(id);
    }

}
