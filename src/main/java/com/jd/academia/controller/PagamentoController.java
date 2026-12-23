package com.jd.academia.controller;

import java.util.List;
import java.util.UUID;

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

import com.jd.academia.dto.pagamento.PagamentoCreateDTO;
import com.jd.academia.dto.pagamento.PagamentoResponseDTO;
import com.jd.academia.dto.pagamento.PagamentoUpdateDTO;
import com.jd.academia.service.PagamentoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/pagamentos")
@Tag(name = "Pagamentos", description = "Gerenciamento de pagamentos.")
public class PagamentoController {

    private final PagamentoService pagamentoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Cadastrar pagamentos",
    description = "cadastra um plano de pagamento no sistema.")
    public PagamentoResponseDTO cadastrar(@RequestBody PagamentoCreateDTO dto) {

        return pagamentoService.cadastrar(dto);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO', 'USER')")
    @Operation(summary = "Listar todos os pagamentos",
    description = "Lista todos os pagamentos e seus status no sistema.")
    public List<PagamentoResponseDTO> listarTodos() {

        return pagamentoService.listarTodos();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO', 'USER')")
    @Operation(summary = "Buscar pagamento pelo id",
    description = "Busca um pagamento exclusivo no sistema pelo seu id.")
    public PagamentoResponseDTO buscarPorId(@PathVariable UUID id) {

        return pagamentoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Atualizar um pagamento",
    description = "Atualiza um pagamento exclusivo no sistema.")
    public PagamentoResponseDTO atualizar(@PathVariable UUID id, @RequestBody PagamentoUpdateDTO dto) {

        return pagamentoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','FUNCIONARIO')")
    @Operation(summary = "Excluir um pagamento pelo id",
    description = "Apaga um pagamento excusivo e especifico pelo nº identificador.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable UUID id) {

        pagamentoService.remover(id);
    }
}
