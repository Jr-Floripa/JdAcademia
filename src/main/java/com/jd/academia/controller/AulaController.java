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

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/aulas")
@RequiredArgsConstructor
@Tag(name = "Aulas", description = "Gerenciamento de aulas, turmas e instrutores.")
public class AulaController {

    private final AulaService aulaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar aulas",
    description = "Cria um nova aula no sistema.")
    public AulaResponseDTO cadastrar(@RequestBody AulaCreateDTO dto) {

        return aulaService.cadastrar(dto);
    }

    @GetMapping
    @Operation(summary = "Listar aulas",
    description = "Lista as aula cadastradas no sistema.")
    public List<AulaResponseDTO> listarTodas() {

        return aulaService.listarTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca aulas pelo nº identificador.",
    description = "Busca uma aula expecifica no sistema.")
    public AulaResponseDTO buscarPorId(@PathVariable Integer id) {

        return aulaService.buscarPorId(id);
    }

    @GetMapping("/turno/{turno}")
    @Operation(summary = "Busca todas aulas pelo turno",
    description = "Busca aula por especificação(turno) no sistema.")
    public List<AulaResponseDTO> buscarPorTurno(@PathVariable Turno turno) {

        return aulaService.buscarPorTurno(turno);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Cadastrar aulas",
    description = "Atualiza aula já cadastrada no sistema.")
    public AulaResponseDTO atualizar(@PathVariable Integer id, @RequestBody AulaUpdateDTO dto) {

        return aulaService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Excluir aulas",
    description = "Exclui aula no sistema e todos que estão ligados a ela.")
    public void remover(@PathVariable Integer id) {

        aulaService.remover(id);
    }

}
