package br.seuprojeto.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.seuprojeto.cadastro.domain.Disciplina;
import java.util.Optional;
import java.util.List;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    Optional<Disciplina> findByCodigo(String codigo);
    List<Disciplina> findByProfessorId(Long professorId);
}
