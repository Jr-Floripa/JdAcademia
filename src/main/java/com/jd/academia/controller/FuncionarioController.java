package com.jd.academia.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.jd.academia.dto.funcionario.FuncionarioCreateDTO;
import com.jd.academia.dto.funcionario.FuncionarioResponseDTO;
import com.jd.academia.dto.funcionario.FuncionarioUpdateDTO;
import com.jd.academia.service.FuncionarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/funcionarios")
@Tag(name = "Funcionários", description = "Gerenciamento de Colaboradores.")
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Cadastrar funcionário",
    description = "Cria um novo funcionário no sistema.")
    public FuncionarioResponseDTO cadastrar(@Valid @RequestBody FuncionarioCreateDTO dto) {

        return funcionarioService.cadastrar(dto);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Listar todos colaboradores",
    description = "Lista todos os colaboradores cadastrados no sistema.")
    public List<FuncionarioResponseDTO> listarTodos() {
            Authentication authentication = SecurityContextHolder
            .getContext().getAuthentication();

                System.out.println(authentication.getAuthorities());
        return funcionarioService.listarTodos();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Busca um funcionário por id",
    description = "Busca um funcionário especifico no sistema por seu nº identificador.")
    public FuncionarioResponseDTO buscarPorId(@PathVariable Integer id) {

        return funcionarioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Atualizar funcionário por id ",
    description = "Atualiza dados cadastrais de um funcionário no sistema.")
    public FuncionarioResponseDTO atualizar(@PathVariable Integer id,
        @Valid  @RequestBody FuncionarioUpdateDTO dto) {

        return funcionarioService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Apagar um funcionário por id",
    description = "Apaga um funcionário existente no sistema por seu nº identificador.")
    public void remover(@PathVariable Integer id) {

        funcionarioService.remover(id);
    }


}
