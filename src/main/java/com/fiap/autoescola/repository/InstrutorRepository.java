package com.fiap.autoescola.repository;

import com.fiap.autoescola.domain.Instrutor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InstrutorRepository extends JpaRepository<Instrutor, Long> {
    boolean existsByEmail(String email);
    boolean existsByCnh(String cnh);
    List<Instrutor> findByAtivoTrue();
    Optional<Instrutor> findByIdAndAtivoTrue(Long id);
}
