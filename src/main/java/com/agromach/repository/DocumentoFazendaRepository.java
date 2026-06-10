package com.agromach.repository;

import com.agromach.entity.DocumentoFazenda;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA de DocumentoFazenda. Fornece operacoes de persistencia e consultas ao banco via Spring Data.
 */
public interface DocumentoFazendaRepository extends JpaRepository<DocumentoFazenda, Long> {
}
