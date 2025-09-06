package com.fiap.autoescola.service;

import com.fiap.autoescola.domain.*;
import com.fiap.autoescola.dto.AgendamentoRequestDTO;
import com.fiap.autoescola.dto.CancelamentoRequestDTO;
import com.fiap.autoescola.repository.AgendamentoRepository;
import com.fiap.autoescola.repository.AlunoRepository;
import com.fiap.autoescola.repository.InstrutorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.*;
import java.util.List;
import java.util.Random;

@Service
public class AgendamentoService {

    private final AgendamentoRepository repo;
    private final AlunoService alunoService;
    private final InstrutorService instrutorService;
    private final InstrutorRepository instrutorRepository;

    public AgendamentoService(AgendamentoRepository repo, AlunoService alunoService, InstrutorService instrutorService, InstrutorRepository instrutorRepository) {
        this.repo = repo;
        this.alunoService = alunoService;
        this.instrutorService = instrutorService;
        this.instrutorRepository = instrutorRepository;
    }

    public Page<Agendamento> listar(Pageable pageable) {
        return repo.findAll(pageable);
    }

    @Transactional
    public Agendamento agendar(AgendamentoRequestDTO dto) {
        var aluno = alunoService.buscarAtivo(dto.alunoId());

        Instrutor instrutor = null;
        if (dto.instrutorId() != null) {
            instrutor = instrutorService.buscarAtivo(dto.instrutorId());
        }

        LocalDateTime inicio = dto.dataHora().withMinute(0).withSecond(0).withNano(0);
        // Duração fixa de 1h
        LocalDateTime fim = inicio.plusHours(1);

        validarRegrasAgendamento(aluno, instrutor, inicio);

        if (instrutor == null) {
            instrutor = escolherInstrutorDisponivel(inicio);
        }

        var agendamento = Agendamento.builder()
                .aluno(aluno)
                .instrutor(instrutor)
                .inicio(inicio)
                .fim(fim)
                .status(StatusAgendamento.AGENDADO)
                .build();
        return repo.save(agendamento);
    }

    private void validarRegrasAgendamento(Aluno aluno, Instrutor instrutor, LocalDateTime inicio) {
        // horário de funcionamento: seg-sáb, 06:00-21:00
        DayOfWeek dow = inicio.getDayOfWeek();
        if (dow == DayOfWeek.SUNDAY) {
            throw new IllegalArgumentException("Agendamentos apenas de segunda a sábado");
        }
        LocalTime time = inicio.toLocalTime();
        if (time.isBefore(LocalTime.of(6,0)) || !time.isBefore(LocalTime.of(21,0))) {
            throw new IllegalArgumentException("Horário permitido: 06:00 às 21:00");
        }
        // antecedência mínima 30 min
        if (inicio.isBefore(LocalDateTime.now().plusMinutes(30))) {
            throw new IllegalArgumentException("Agendar com pelo menos 30 minutos de antecedência");
        }
        // aluno deve estar ativo (já garantido na busca)

        // máximo 2 instruções por dia por aluno
        LocalDate startOfDay = inicio.toLocalDate();
        LocalDateTime dayStart = startOfDay.atStartOfDay();
        LocalDateTime dayEnd = dayStart.plusDays(1).minusSeconds(1);
        long count = repo.countByAlunoAndInicioBetweenAndStatus(aluno, dayStart, dayEnd, StatusAgendamento.AGENDADO);
        if (count >= 2) {
            throw new IllegalArgumentException("Aluno já possui 2 instruções no dia");
        }
        // conflito do instrutor (se já escolhido)
        if (instrutor != null) {
            boolean conflict = repo.existsByInstrutorAndInicioAndStatus(instrutor, inicio, StatusAgendamento.AGENDADO);
            if (conflict) throw new IllegalArgumentException("Instrutor indisponível nesse horário");
        }
    }

    private Instrutor escolherInstrutorDisponivel(LocalDateTime inicio) {
        List<Instrutor> ativos = instrutorRepository.findByAtivoTrue();
        var rnd = new Random();
        // tenta algumas vezes escolher aleatório disponível
        for (int i=0; i<ativos.size(); i++) {
            Instrutor candidate = ativos.get(rnd.nextInt(ativos.size()));
            boolean conflict = repo.existsByInstrutorAndInicioAndStatus(candidate, inicio, StatusAgendamento.AGENDADO);
            if (!conflict) return candidate;
        }
        throw new IllegalArgumentException("Nenhum instrutor disponível para o horário informado");
    }

    @Transactional
    public Agendamento cancelar(CancelamentoRequestDTO dto) {
        var agendamento = repo.findById(dto.agendamentoId()).orElseThrow();
        if (agendamento.getStatus() == StatusAgendamento.CANCELADO) return agendamento;

        // antecedência mínima de 24h
        if (LocalDateTime.now().isAfter(agendamento.getInicio().minusHours(24))) {
            throw new IllegalArgumentException("Cancelamento somente com 24h de antecedência");
        }

        agendamento.setStatus(StatusAgendamento.CANCELADO);
        agendamento.setMotivoCancelamento(dto.motivo());
        agendamento.setCanceladoEm(LocalDateTime.now());
        return repo.save(agendamento);
    }
}
