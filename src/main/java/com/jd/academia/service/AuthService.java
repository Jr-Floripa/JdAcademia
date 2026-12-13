package com.jd.academia.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.jd.academia.dto.auth.AuthRequestDTO;
import com.jd.academia.dto.auth.AuthResponseDTO;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    public AuthResponseDTO login(AuthRequestDTO request) {

        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
        request.email(),
        request.password()));

        String token = jwtService.generateToken(request.email());

        return new AuthResponseDTO(token);
    }
}