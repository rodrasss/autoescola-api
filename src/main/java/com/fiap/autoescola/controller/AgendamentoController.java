package com.fiap.autoescola.controller;

import com.fiap.autoescola.domain.Agendamento;
import com.fiap.autoescola.dto.AgendamentoListDTO;
import com.fiap.autoescola.dto.AgendamentoRequestDTO;
import com.fiap.autoescola.dto.CancelamentoRequestDTO;
import com.fiap.autoescola.service.AgendamentoService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }

    @PostMapping
    public AgendamentoListDTO agendar(@RequestBody @Valid AgendamentoRequestDTO dto) {
        var a = service.agendar(dto);
        return new AgendamentoListDTO(a.getId(),
                a.getAluno().getId(),
                a.getInstrutor() != null ? a.getInstrutor().getId() : null,
                a.getInicio(),
                a.getFim(),
                a.getStatus());
    }

    @GetMapping
    public Page<AgendamentoListDTO> listar(Pageable pageable) {
        Page<Agendamento> page = service.listar(pageable);
        return new PageImpl<>(
                page.stream().map(a -> new AgendamentoListDTO(
                        a.getId(),
                        a.getAluno().getId(),
                        a.getInstrutor() != null ? a.getInstrutor().getId() : null,
                        a.getInicio(),
                        a.getFim(),
                        a.getStatus()
                )).collect(Collectors.toList()),
                pageable,
                page.getTotalElements()
        );
    }

    @PostMapping("/cancelar")
    public AgendamentoListDTO cancelar(@RequestBody @Valid CancelamentoRequestDTO dto) {
        var a = service.cancelar(dto);
        return new AgendamentoListDTO(a.getId(),
                a.getAluno().getId(),
                a.getInstrutor() != null ? a.getInstrutor().getId() : null,
                a.getInicio(),
                a.getFim(),
                a.getStatus());
    }
}
