package br.seuprojeto.cadastro.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.seuprojeto.cadastro.domain.AlunoDisciplina;
import java.util.Optional;
import java.util.List;

public interface AlunoDisciplinaRepository extends JpaRepository<AlunoDisciplina, Long> {
    Optional<AlunoDisciplina> findByAlunoIdAndDisciplinaId(Long alunoId, Long disciplinaId);
    List<AlunoDisciplina> findAllByAlunoId(Long alunoId);
    List<AlunoDisciplina> findAllByDisciplinaIdAndMatriculado(Long disciplinaId, Boolean matriculado);
}
