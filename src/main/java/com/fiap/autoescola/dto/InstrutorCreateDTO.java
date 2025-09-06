package com.fiap.autoescola.dto;

import com.fiap.autoescola.domain.Especialidade;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record InstrutorCreateDTO(
        @NotBlank String nome,
        @Email String email,
        @NotBlank String cnh,
        @NotNull Especialidade especialidade,
        @Valid EnderecoDTO endereco
) {}
