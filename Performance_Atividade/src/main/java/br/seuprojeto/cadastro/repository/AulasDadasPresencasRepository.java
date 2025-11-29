package br.seuprojeto.cadastro.repository;

import br.seuprojeto.cadastro.domain.AulasDadasPresencas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AulasDadasPresencasRepository extends JpaRepository<AulasDadasPresencas, Long> {

    @Query("select count(p) from AulasDadasPresencas p where p.aluno.id = :alunoId and p.aulaDada.disciplina.id = :disciplinaId and p.falta = true")
    long countFaltasByAlunoAndDisciplina(@Param("alunoId") Long alunoId, @Param("disciplinaId") Long disciplinaId);
}
