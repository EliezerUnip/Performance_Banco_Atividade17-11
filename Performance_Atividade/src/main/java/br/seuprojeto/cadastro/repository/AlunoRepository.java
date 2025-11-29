package br.seuprojeto.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.seuprojeto.cadastro.domain.Aluno;

public interface AlunoRepository extends JpaRepository<Aluno, Long> {}
