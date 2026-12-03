package com.jd.academia.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jd.academia.dto.AlunoCreateDTO;
import com.jd.academia.dto.AlunoResponseDTO;
import com.jd.academia.dto.AlunoUpdateDTO;
import com.jd.academia.enums.Perfil;
import com.jd.academia.exeption.DuplicateResourceException;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.Aluno;
import com.jd.academia.repository.AlunoRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class AlunoService {

    private final AlunoRepository alunoRepository;
    private final PasswordEncoder passwordEncoder;

    public AlunoResponseDTO cadastrar(AlunoCreateDTO dto) {

        if (alunoRepository.existsByCpf(dto.cpf())) {
            throw new DuplicateResourceException(
                    "CPF já cadastrado."
            );
        }

        if (alunoRepository.existsByEmail(dto.email())) {
            throw new DuplicateResourceException(
                    "E-mail já cadastrado."
            );
        }

        Aluno aluno = new Aluno();

        aluno.setCpf(dto.cpf());
        aluno.setNome(dto.nome());
        aluno.setEmail(dto.email());
        aluno.setEndereco(dto.endereco());
        aluno.setTelefone(dto.telefone());

        aluno.setPerfil(Perfil.ROLE_USER);

        aluno.setPasswordHash(
                passwordEncoder.encode(dto.password())
        );

        Aluno salvo = alunoRepository.save(aluno);

        return toResponseDTO(salvo);
    }

    @Transactional()
    public List<AlunoResponseDTO> listarTodos() {

    return alunoRepository.findAll()
            .stream()
            .map(this::toResponseDTO)
            .toList();
    }

    @Transactional()
    public AlunoResponseDTO buscarPorId(Integer id) {

    Aluno aluno = alunoRepository.findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Aluno não encontrado."
                    ));

    return toResponseDTO(aluno);
    }

    public AlunoResponseDTO atualizar(
        Integer id,
        AlunoUpdateDTO dto) {

    Aluno aluno = alunoRepository
            .findById(id)
            .orElseThrow(() ->
                    new ResourceNotFoundException(
                            "Aluno não encontrado."
                    ));

        aluno.setNome(dto.nome());
        aluno.setEmail(dto.email());
        aluno.setEndereco(dto.endereco());
        aluno.setTelefone(dto.telefone());

        return toResponseDTO(
            alunoRepository.save(aluno));
    }

    public void remover(Integer id) {

        if (!alunoRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Aluno não encontrado."
            );
        }

        alunoRepository.deleteById(id);
    }

    private AlunoResponseDTO toResponseDTO(
        Aluno aluno) {

    return new AlunoResponseDTO(
            aluno.getId(),
            aluno.getCpf(),
            aluno.getNome(),
            aluno.getEmail(),
            aluno.getEndereco(),
            aluno.getTelefone(),
            aluno.getPerfil()
    );
    }


}
