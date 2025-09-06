package com.fiap.autoescola.domain;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class Endereco {
    @NotBlank private String logradouro;
    private String numero; // opcional
    private String complemento; // opcional
    @NotBlank private String bairro;
    @NotBlank private String cidade;
    @NotBlank @Pattern(regexp = "^[A-Z]{2}$", message = "UF deve ter 2 letras maiúsculas") private String uf;
    @NotBlank private String cep;
}
