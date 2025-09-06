package com.fiap.autoescola.service;

import com.fiap.autoescola.domain.Aluno;
import com.fiap.autoescola.dto.AlunoCreateDTO;
import com.fiap.autoescola.dto.AlunoUpdateDTO;
import com.fiap.autoescola.mapper.Mappers;
import com.fiap.autoescola.repository.AlunoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlunoService {
    private final AlunoRepository repo;

    public AlunoService(AlunoRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Aluno criar(AlunoCreateDTO dto) {
        var aluno = Aluno.builder()
                .nome(dto.nome())
                .email(dto.email())
                .cpf(dto.cpf())
                .telefone(dto.telefone())
                .endereco(Mappers.toEndereco(dto.endereco()))
                .ativo(true)
                .build();
        return repo.save(aluno);
    }

    public Page<Aluno> listar(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Transactional
    public Aluno atualizar(Long id, AlunoUpdateDTO dto) {
        var aluno = repo.findById(id).orElseThrow();
        // Regras: não permitir alterar email, cpf
        aluno.setNome(dto.nome());
        aluno.setTelefone(dto.telefone());
        aluno.setEndereco(Mappers.toEndereco(dto.endereco()));
        return repo.save(aluno);
    }

    @Transactional
    public void excluirLogicamente(Long id) {
        var aluno = repo.findById(id).orElseThrow();
        aluno.setAtivo(false);
        repo.save(aluno);
    }

    public Aluno buscarAtivo(Long id) {
        return repo.findByIdAndAtivoTrue(id).orElseThrow();
    }
}
