package com.fiap.autoescola.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record AgendamentoRequestDTO(
        @NotNull Long alunoId,
        Long instrutorId, // opcional
        @NotNull @Future LocalDateTime dataHora
) {}
