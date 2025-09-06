package com.fiap.autoescola.dto;

import com.fiap.autoescola.domain.StatusAgendamento;

import java.time.LocalDateTime;

public record AgendamentoListDTO(
        Long id,
        Long alunoId,
        Long instrutorId,
        LocalDateTime inicio,
        LocalDateTime fim,
        StatusAgendamento status
) {}
