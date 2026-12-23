package com.jd.academia.service;


import java.util.Optional;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.jd.academia.model.Aluno;
import com.jd.academia.model.Funcionario;
import com.jd.academia.repository.AlunoRepository;
import com.jd.academia.repository.FuncionarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final AlunoRepository alunoRepository;

    private final FuncionarioRepository funcionarioRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        Optional<Aluno> aluno = alunoRepository.findByEmail(email);

        if (aluno.isPresent()) {
                return User.builder().username(aluno.get().getEmail())
                .password(aluno.get().getPasswordHash())
                .roles(aluno.get().getPerfil().name()
                .replace("ROLE_", ""))
                .build();
        }

        Optional<Funcionario> funcionario = funcionarioRepository.findByEmail(email);

        if (funcionario.isPresent()) {

            System.out.println("PERFIL ENCONTRADO = " + funcionario.get().getPerfil());
            UserDetails user = User.builder().username(funcionario.get().getEmail())
            .password(funcionario.get().getPasswordHash())
            .roles(funcionario.get().getPerfil()
            .name().replace("ROLE_", ""))
            .build();

            System.out.println("AUTHORITIES = " + user.getAuthorities());

            return user;
        }

        

        /*if (funcionario.isPresent()) {
                return User.builder().username(funcionario.get().getEmail())
                .password(funcionario.get().getPasswordHash())
                .roles(funcionario.get().getPerfil().name()
                .replace("ROLE_", ""))
                .build();
        }*/

        throw new UsernameNotFoundException("Usuário não encontrado.");
    }
}