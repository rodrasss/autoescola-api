package com.fiap.autoescola.domain;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import java.time.OffsetDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
@Entity
public class Aluno {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank private String nome;

    @Email @Column(unique = true, nullable = false)
    private String email;

    private String telefone;

    @NotBlank @Column(unique = true, nullable = false)
    private String cpf;

    @Valid
    @Embedded
    private Endereco endereco;

    @Column(nullable = false)
    private boolean ativo = true;

    @Column(nullable = false)
    private OffsetDateTime criadoEm = OffsetDateTime.now();
}
