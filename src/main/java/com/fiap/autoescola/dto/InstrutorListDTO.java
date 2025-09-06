package com.fiap.autoescola.dto;

import com.fiap.autoescola.domain.Especialidade;

public record InstrutorListDTO(
        Long id,
        String nome,
        String email,
        String cnh,
        Especialidade especialidade
) {}
