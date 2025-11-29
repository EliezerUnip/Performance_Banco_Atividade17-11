package br.seuprojeto.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.seuprojeto.cadastro.domain.Professor;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {}
