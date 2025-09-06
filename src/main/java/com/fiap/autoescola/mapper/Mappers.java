package com.fiap.autoescola.mapper;

import com.fiap.autoescola.domain.Endereco;
import com.fiap.autoescola.domain.Aluno;
import com.fiap.autoescola.domain.Instrutor;
import com.fiap.autoescola.dto.*;

public class Mappers {
    public static Endereco toEndereco(EnderecoDTO dto) {
        if (dto == null) return null;
        return new Endereco(dto.logradouro(), dto.numero(), dto.complemento(),
                dto.bairro(), dto.cidade(), dto.uf(), dto.cep());
    }

    public static InstrutorListDTO toListDTO(Instrutor i) {
        return new InstrutorListDTO(i.getId(), i.getNome(), i.getEmail(), i.getCnh(), i.getEspecialidade());
    }

    public static AlunoListDTO toListDTO(Aluno a) {
        return new AlunoListDTO(a.getId(), a.getNome(), a.getEmail(), a.getCpf());
    }
}
