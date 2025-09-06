package com.fiap.autoescola.repository;

import com.fiap.autoescola.domain.Aluno;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {
    boolean existsByEmail(String email);
    boolean existsByCpf(String cpf);
    List<Aluno> findByAtivoTrue();
    Optional<Aluno> findByIdAndAtivoTrue(Long id);
}
