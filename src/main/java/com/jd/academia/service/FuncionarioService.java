package com.jd.academia.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jd.academia.dto.FuncionarioCreateDTO;
import com.jd.academia.dto.FuncionarioResponseDTO;
import com.jd.academia.dto.FuncionarioUpdateDTO;
import com.jd.academia.enums.Perfil;
import com.jd.academia.exeption.DuplicateResourceException;
import com.jd.academia.exeption.ResourceNotFoundException;
import com.jd.academia.model.Funcionario;
import com.jd.academia.repository.FuncionarioRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class FuncionarioService {

    private final FuncionarioRepository funcionarioRepository;
    private final PasswordEncoder passwordEncoder;

    public FuncionarioResponseDTO cadastrar(
        FuncionarioCreateDTO dto) {

        if (funcionarioRepository.existsByCpf(dto.cpf())) {
            throw new DuplicateResourceException(
                    "CPF já cadastrado."
            );
        }

        if (funcionarioRepository.existsByEmail(dto.email())) {
            throw new DuplicateResourceException(
                    "E-mail já cadastrado."
            );
        }

        Funcionario funcionario = new Funcionario();

        funcionario.setCpf(dto.cpf());
        funcionario.setNome(dto.nome());
        funcionario.setEmail(dto.email());
        funcionario.setEndereco(dto.endereco());
        funcionario.setTelefone(dto.telefone());
        funcionario.setProfissao(dto.profissao());
        funcionario.setCategoria(dto.categoria());
        funcionario.setPerfil(Perfil.ROLE_FUNCIONARIO);
        funcionario.setPasswordHash(
                passwordEncoder.encode(dto.password())
        );

        Funcionario salvo =
                funcionarioRepository.save(funcionario);

        return toResponseDTO(salvo);
    }

    @Transactional()
    public List<FuncionarioResponseDTO> listarTodos() {

        return funcionarioRepository.findAll()
            .stream()
            .map(this::toResponseDTO)
            .toList();
    }

    @Transactional()
    public FuncionarioResponseDTO buscarPorId(Integer id) {

        Funcionario funcionario =
                funcionarioRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Funcionário não encontrado."
                                ));

        return toResponseDTO(funcionario);
    }

    public FuncionarioResponseDTO atualizar(
        Integer id,
        FuncionarioUpdateDTO dto) {

        Funcionario funcionario =
                funcionarioRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Funcionário não encontrado."
                                ));

        funcionario.setNome(dto.nome());
        funcionario.setEmail(dto.email());
        funcionario.setEndereco(dto.endereco());
        funcionario.setTelefone(dto.telefone());
        funcionario.setProfissao(dto.profissao());
        funcionario.setCategoria(dto.categoria());

        return toResponseDTO(
                funcionarioRepository.save(funcionario)
        );
    }

    public void remover(Integer id) {

        if (!funcionarioRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Funcionário não encontrado."
            );
        }

        funcionarioRepository.deleteById(id);
    }

    private FuncionarioResponseDTO toResponseDTO(
        Funcionario funcionario) {

    return new FuncionarioResponseDTO(
            funcionario.getId(),
            funcionario.getCpf(),
            funcionario.getNome(),
            funcionario.getEmail(),
            funcionario.getEndereco(),
            funcionario.getTelefone(),
            funcionario.getPerfil(),
            funcionario.getProfissao(),
            funcionario.getCategoria()
    );
}

}
