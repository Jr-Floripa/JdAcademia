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

import com.jd.academia.dto.AlunoCreateDTO;
import com.jd.academia.dto.AlunoResponseDTO;
import com.jd.academia.dto.AlunoUpdateDTO;
import com.jd.academia.service.AlunoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/alunos")
@RequiredArgsConstructor
public class AlunoController {

    private final AlunoService alunoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlunoResponseDTO cadastrar(
            @RequestBody AlunoCreateDTO dto) {

        return alunoService.cadastrar(dto);
    }

    @GetMapping
    public List<AlunoResponseDTO> listarTodos() {

        return alunoService.listarTodos();
    }

    @GetMapping("/{id}")
    public AlunoResponseDTO buscarPorId(
            @PathVariable Integer id) {

        return alunoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public AlunoResponseDTO atualizar(
            @PathVariable Integer id,
            @RequestBody AlunoUpdateDTO dto) {

        return alunoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(
            @PathVariable Integer id) {

        alunoService.remover(id);
    }

}
