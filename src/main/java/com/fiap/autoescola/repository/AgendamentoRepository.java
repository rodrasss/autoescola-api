package com.fiap.autoescola.repository;

import com.fiap.autoescola.domain.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
    boolean existsByInstrutorAndInicioAndStatus(Instrutor instrutor, LocalDateTime inicio, StatusAgendamento status);
    long countByAlunoAndInicioBetweenAndStatus(Aluno aluno, LocalDateTime start, LocalDateTime end, StatusAgendamento status);
    List<Agendamento> findByInstrutorAndInicioBetweenAndStatus(Instrutor instrutor, LocalDateTime start, LocalDateTime end, StatusAgendamento status);
}
