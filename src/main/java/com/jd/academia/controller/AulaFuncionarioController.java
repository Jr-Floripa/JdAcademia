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

import com.jd.academia.dto.aulaFuncionario.AulaFuncionarioCreateDTO;
import com.jd.academia.dto.aulaFuncionario.AulaFuncionarioResponseDTO;
import com.jd.academia.dto.aulaFuncionario.AulaFuncionarioUpdateDTO;
import com.jd.academia.service.AulaFuncionarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

 
@RestController
@RequiredArgsConstructor
@RequestMapping("/aulas-funcionarios")
@Tag(name = "Aula Funcionário", description = "Gerenciamento de aulas, datas e instrutores.")
public class AulaFuncionarioController {

    private final AulaFuncionarioService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Cadastrar relação funcionários x aulas",
    description = "Cadastro das aula junto ao funcionário responsavel no sistema.")
    public AulaFuncionarioResponseDTO cadastrar(@RequestBody AulaFuncionarioCreateDTO dto) {

        return service.cadastrar(dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Listar Aulas x Funcionarios",
    description = "Lista as aula cadastradas junto ao funcionário responsavel no sistema.")
    public List<AulaFuncionarioResponseDTO>listarTodos() {

        return service.listarTodos();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar por id. ",
    description = "Busca das aula junto ao funcionário responsavel no sistema pelo nº identificador.")
    public AulaFuncionarioResponseDTO buscarPorId(@PathVariable Long id) {

        return service.buscarPorId(id);
    }

    @GetMapping("/aula/{aulaId}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Busca funcionários x AULAS",
    description = "Busca das aula junto ao funcionário pelo nome da aula.")
    public List<AulaFuncionarioResponseDTO>buscarPorAula(@PathVariable Integer aulaId) {

        return service.buscarPorAula(aulaId);
    }

    @GetMapping("/funcionario/{funcionarioId}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Busca FUNCIONÁRIOS x aulas",
    description = "Busca das aula junto ao funcionário pelo nome do funcionário.")
    public List<AulaFuncionarioResponseDTO>buscarPorFuncionario(@PathVariable Integer funcionarioId) {

        return service.buscarPorFuncionario(funcionarioId);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Atualizar funcionários x aulas",
    description = "Atualiza relação entre aula e funcionário no sistema.")
    public AulaFuncionarioResponseDTO atualizar(@PathVariable Long id, @RequestBody AulaFuncionarioUpdateDTO dto) {

        return service.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Apaga funcionários x aulas",
    description = "Apaga relação entre aula e funcionário no sistema.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {

        service.remover(id);
    }


}
