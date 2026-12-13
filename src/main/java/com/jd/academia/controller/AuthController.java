package com.jd.academia.controller;


import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.jd.academia.dto.auth.AuthRequestDTO;
import com.jd.academia.dto.auth.AuthResponseDTO;
import com.jd.academia.service.AuthService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "Endpoints de autenticação da aplicação")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @ResponseStatus(HttpStatus.OK)
    @Operation(summary = "Realizar login", description = "Autentica um usuário e retorna um JWT")
    public AuthResponseDTO login(@Valid @RequestBody AuthRequestDTO request) {

        return authService.login(request);
    }
}
