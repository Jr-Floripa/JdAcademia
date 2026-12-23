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

import com.jd.academia.dto.itinerario.ItinerarioCreateDTO;
import com.jd.academia.dto.itinerario.ItinerarioResponseDTO;
import com.jd.academia.dto.itinerario.ItinerarioUpdateDTO;
import com.jd.academia.enums.DiaSemana;
import com.jd.academia.service.ItinerarioService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/itinerarios")
@Tag(name = "Itinerarios", description = "Gerenciamento de aulas dias e horários.")
public class ItinerarioController {

    private final ItinerarioService itinerarioService;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Cadastrar um novo itinerário",
    description = "Cadastra novo itinerário no sistema.")
    @ResponseStatus(HttpStatus.CREATED)
    public ItinerarioResponseDTO cadastrar(@RequestBody ItinerarioCreateDTO dto) {

        return itinerarioService.cadastrar(dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Listar todos itinerário cadastrados",
    description = "Lista os itinerários existente no sistema.")
    public List<ItinerarioResponseDTO> listarTodos() {

        return itinerarioService.listarTodos();
    }

    @GetMapping("/{codigo}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar itinerário por código",
    description = "Busca um itinerário existente no sistema por seu código ex 'musc01'.")
    public ItinerarioResponseDTO buscarPorCodigo(@PathVariable String codigo) {

        return itinerarioService.buscarPorCodigo(codigo);
    }

    @GetMapping("/dia/{diaSemana}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Buscar itinerário por dia da semana",
    description = "Busca os itinerários existente no sistema pelo dia da semana.")
    public List<ItinerarioResponseDTO> buscarPorDiaSemana(@PathVariable DiaSemana diaSemana) {

        return itinerarioService.buscarPorDiaSemana(diaSemana);
    }

    @PutMapping("/{codigo}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Atualizar itinerário por código",
    description = "Atualiza um itinerário existente no sistema por seu código único.")
    public ItinerarioResponseDTO atualizar(@PathVariable String codigo, @RequestBody ItinerarioUpdateDTO dto) {

        return itinerarioService.atualizar(codigo, dto);
    }

    @DeleteMapping("/{codigo}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Apagar itinerário por id",
    description = "Apaga um itinerário existente no sistema por seu código único.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable String codigo) {

        itinerarioService.remover(codigo);
    }
}
