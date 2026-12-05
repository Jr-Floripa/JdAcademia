package com.jd.academia.controller;

import java.util.List;
import java.util.UUID;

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

import com.jd.academia.dto.pagamento.PagamentoCreateDTO;
import com.jd.academia.dto.pagamento.PagamentoResponseDTO;
import com.jd.academia.dto.pagamento.PagamentoUpdateDTO;
import com.jd.academia.service.PagamentoService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pagamentos")
@RequiredArgsConstructor
public class PagamentoController {

    private final PagamentoService pagamentoService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PagamentoResponseDTO cadastrar(@RequestBody PagamentoCreateDTO dto) {

        return pagamentoService.cadastrar(dto);
    }

    @GetMapping
    public List<PagamentoResponseDTO> listarTodos() {

        return pagamentoService.listarTodos();
    }

    @GetMapping("/{id}")
    public PagamentoResponseDTO buscarPorId(@PathVariable UUID id) {

        return pagamentoService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public PagamentoResponseDTO atualizar(@PathVariable UUID id, @RequestBody PagamentoUpdateDTO dto) {

        return pagamentoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable UUID id) {

        pagamentoService.remover(id);
    }
}
