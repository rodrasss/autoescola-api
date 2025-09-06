package com.fiap.autoescola.dto;

public record AlunoListDTO(
        Long id,
        String nome,
        String email,
        String cpf
) {}
