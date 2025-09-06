package com.fiap.autoescola.service;

import com.fiap.autoescola.domain.Instrutor;
import com.fiap.autoescola.dto.InstrutorCreateDTO;
import com.fiap.autoescola.dto.InstrutorUpdateDTO;
import com.fiap.autoescola.mapper.Mappers;
import com.fiap.autoescola.repository.InstrutorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InstrutorService {
    private final InstrutorRepository repo;

    public InstrutorService(InstrutorRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public Instrutor criar(InstrutorCreateDTO dto) {
        var instrutor = Instrutor.builder()
                .nome(dto.nome())
                .email(dto.email())
                .cnh(dto.cnh())
                .especialidade(dto.especialidade())
                .endereco(Mappers.toEndereco(dto.endereco()))
                .ativo(true)
                .build();
        return repo.save(instrutor);
    }

    public Page<Instrutor> listar(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Transactional
    public Instrutor atualizar(Long id, InstrutorUpdateDTO dto) {
        var instrutor = repo.findById(id).orElseThrow();
        // Regras: não permitir alterar email, cnh, especialidade
        instrutor.setNome(dto.nome());
        instrutor.setTelefone(dto.telefone());
        instrutor.setEndereco(Mappers.toEndereco(dto.endereco()));
        return repo.save(instrutor);
    }

    @Transactional
    public void excluirLogicamente(Long id) {
        var instrutor = repo.findById(id).orElseThrow();
        instrutor.setAtivo(false);
        repo.save(instrutor);
    }

    public Instrutor buscarAtivo(Long id) {
        return repo.findByIdAndAtivoTrue(id).orElseThrow();
    }
}
