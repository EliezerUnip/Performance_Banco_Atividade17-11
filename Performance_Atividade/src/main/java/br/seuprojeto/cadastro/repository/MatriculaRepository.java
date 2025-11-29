package br.seuprojeto.cadastro.repository;

import br.seuprojeto.cadastro.domain.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    List<Matricula> findByDisciplinaId(Long disciplinaId);
}
