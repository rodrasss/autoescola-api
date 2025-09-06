package com.fiap.autoescola.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;

public record InstrutorUpdateDTO(
        @NotBlank String nome,
        String telefone,
        @Valid EnderecoDTO endereco
) {}
