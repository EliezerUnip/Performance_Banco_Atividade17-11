package br.seuprojeto.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.seuprojeto.cadastro.domain.AulasDadas;

public interface AulasDadasRepository extends JpaRepository<AulasDadas, Long> {
    long countByDisciplinaId(Long disciplinaId);
}
