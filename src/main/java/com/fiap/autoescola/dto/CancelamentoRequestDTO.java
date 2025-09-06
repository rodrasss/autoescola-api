package com.fiap.autoescola.dto;

import com.fiap.autoescola.domain.MotivoCancelamento;
import jakarta.validation.constraints.NotNull;

public record CancelamentoRequestDTO(
        @NotNull Long agendamentoId,
        @NotNull MotivoCancelamento motivo
) {}
