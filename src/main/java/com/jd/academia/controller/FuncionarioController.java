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

import com.jd.academia.dto.FuncionarioCreateDTO;
import com.jd.academia.dto.FuncionarioResponseDTO;
import com.jd.academia.dto.FuncionarioUpdateDTO;
import com.jd.academia.service.FuncionarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/funcionarios")
@RequiredArgsConstructor
public class FuncionarioController {

    private final FuncionarioService funcionarioService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FuncionarioResponseDTO cadastrar(
            @RequestBody FuncionarioCreateDTO dto) {

        return funcionarioService.cadastrar(dto);
    }

    @GetMapping
    public List<FuncionarioResponseDTO> listarTodos() {

        return funcionarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public FuncionarioResponseDTO buscarPorId(
            @PathVariable Integer id) {

        return funcionarioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public FuncionarioResponseDTO atualizar(
            @PathVariable Integer id,
            @RequestBody FuncionarioUpdateDTO dto) {

        return funcionarioService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(
            @PathVariable Integer id) {

        funcionarioService.remover(id);
    }


}
