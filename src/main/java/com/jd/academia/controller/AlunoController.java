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

import com.jd.academia.dto.aluno.AlunoCreateDTO;
import com.jd.academia.dto.aluno.AlunoResponseDTO;
import com.jd.academia.dto.aluno.AlunoUpdateDTO;
import com.jd.academia.service.AlunoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/alunos")
@Tag(name = "Alunos", description = "Gerenciamento de alunos.")
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO','USER')")
    @Operation(summary = "Cadastrar aluno",
    description = "Cria um novo aluno no sistema.")
    public AlunoResponseDTO cadastrar(@Valid @RequestBody AlunoCreateDTO dto) {

        return alunoService.cadastrar(dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Listar alunos.",
    description = "Operação para listar todos os alunos.")
    public List<AlunoResponseDTO> listarTodos() {

        return alunoService.listarTodos();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO','USER')")
    @Operation(summary = "Buscar aluno pelo id.",
    description = "Operação para buscar um aluno por seu nº identificador.")
    public AlunoResponseDTO buscarPorId(@PathVariable Integer id) {

        return alunoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Atualizar aluno.",
    description = "Operação para atualizar um aluno por seu nº identificador.")
    public AlunoResponseDTO atualizar(@PathVariable Integer id, 
        @Valid  @RequestBody AlunoUpdateDTO dto) {

        return alunoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Excluir aluno.",
    description = "Operação para excluir um aluno por seu nº identificador.")
    public void remover(@PathVariable Integer id) {

        alunoService.remover(id);
    }

}
