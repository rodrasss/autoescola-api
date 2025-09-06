package com.fiap.autoescola.controller;

import com.fiap.autoescola.domain.Aluno;
import com.fiap.autoescola.dto.AlunoCreateDTO;
import com.fiap.autoescola.dto.AlunoListDTO;
import com.fiap.autoescola.dto.AlunoUpdateDTO;
import com.fiap.autoescola.mapper.Mappers;
import com.fiap.autoescola.service.AlunoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/alunos")
public class AlunoController {

    private final AlunoService service;

    public AlunoController(AlunoService service) {
        this.service = service;
    }

    @PostMapping
    public AlunoListDTO criar(@RequestBody @Valid AlunoCreateDTO dto) {
        Aluno a = service.criar(dto);
        return Mappers.toListDTO(a);
    }

    @GetMapping
    public Page<AlunoListDTO> listar(Pageable pageable) {
        Page<Aluno> page = service.listar(pageable);
        return new PageImpl<>(
                page.stream().map(Mappers::toListDTO).collect(Collectors.toList()),
                pageable,
                page.getTotalElements()
        );
    }

    @PutMapping("/{id}")
    public AlunoListDTO atualizar(@PathVariable Long id, @RequestBody @Valid AlunoUpdateDTO dto) {
        return Mappers.toListDTO(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluirLogicamente(id);
    }
}
