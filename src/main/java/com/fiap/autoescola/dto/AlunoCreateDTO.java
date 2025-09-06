package com.fiap.autoescola.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record AlunoCreateDTO(
        @NotBlank String nome,
        @Email String email,
        @NotBlank String cpf,
        String telefone,
        @Valid EnderecoDTO endereco
) {}
