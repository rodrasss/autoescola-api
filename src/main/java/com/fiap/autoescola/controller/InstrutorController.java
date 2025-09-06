package com.fiap.autoescola.controller;

import com.fiap.autoescola.domain.Instrutor;
import com.fiap.autoescola.dto.InstrutorCreateDTO;
import com.fiap.autoescola.dto.InstrutorListDTO;
import com.fiap.autoescola.dto.InstrutorUpdateDTO;
import com.fiap.autoescola.mapper.Mappers;
import com.fiap.autoescola.service.InstrutorService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/instrutores")
public class InstrutorController {

    private final InstrutorService service;

    public InstrutorController(InstrutorService service) {
        this.service = service;
    }

    @PostMapping
    public InstrutorListDTO criar(@RequestBody @Valid InstrutorCreateDTO dto) {
        Instrutor i = service.criar(dto);
        return Mappers.toListDTO(i);
    }

    @GetMapping
    public Page<InstrutorListDTO> listar(Pageable pageable) {
        Page<Instrutor> page = service.listar(pageable);
        return new PageImpl<>(
                page.stream().map(Mappers::toListDTO).collect(Collectors.toList()),
                pageable,
                page.getTotalElements()
        );
    }

    @PutMapping("/{id}")
    public InstrutorListDTO atualizar(@PathVariable Long id, @RequestBody @Valid InstrutorUpdateDTO dto) {
        return Mappers.toListDTO(service.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        service.excluirLogicamente(id);
    }
}
