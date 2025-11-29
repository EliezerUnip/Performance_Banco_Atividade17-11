package br.seuprojeto.cadastro.controller;

import br.seuprojeto.cadastro.domain.AlunoDisciplina;
import br.seuprojeto.cadastro.repository.AlunoDisciplinaRepository;
import br.seuprojeto.cadastro.repository.AlunoRepository;
import br.seuprojeto.cadastro.repository.DisciplinaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class MatriculaController {

    @Autowired
    private AlunoRepository alunoRepo;
    @Autowired private DisciplinaRepository disciplinaRepo;
    @Autowired private AlunoDisciplinaRepository adRepo;

    @PostMapping("/aluno/{idAluno}/matricula/{idDisciplina}")
    @Transactional
    public ResponseEntity<?> matricular(@PathVariable Long idAluno, @PathVariable Long idDisciplina) {
        var aluno = alunoRepo.findById(idAluno)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Aluno não encontrado"));
        var disc = disciplinaRepo.findById(idDisciplina)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Disciplina não encontrada"));

        if (adRepo.findByAlunoIdAndDisciplinaId(idAluno, idDisciplina).isPresent())
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Aluno já matriculado nessa disciplina");

        var ad = new AlunoDisciplina();
        ad.setAluno(aluno);
        ad.setDisciplina(disc);
        ad.setMatriculado(true);
        ad.setSituacao(null);
        adRepo.save(ad);
        return ResponseEntity.status(HttpStatus.CREATED).body(ad);
    }

    @DeleteMapping("/aluno/{idAluno}/matricula/{idDisciplina}")
    @Transactional
    public ResponseEntity<?> desmatricular(@PathVariable Long idAluno, @PathVariable Long idDisciplina) {
        var ad = adRepo.findByAlunoIdAndDisciplinaId(idAluno, idDisciplina)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada"));
        ad.setMatriculado(false);
        adRepo.save(ad);
        return ResponseEntity.ok("Desmatriculado");
    }

    @PutMapping("/matricula/{idMatricula}/nota1")
    @Transactional
    public ResponseEntity<?> lancarNota1Bim(@PathVariable Long idMatricula,
                                            @RequestParam Double nota,
                                            @RequestParam(required = false) Integer faltas) {
        var matricula = adRepo.findById(idMatricula)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada"));

        matricula.atualizarNota1Bim(nota, faltas);
        adRepo.save(matricula);

        return ResponseEntity.ok(matricula);
    }

    @PutMapping("/matricula/{idMatricula}/nota2")
    @Transactional
    public ResponseEntity<?> lancarNota2Bim(@PathVariable Long idMatricula,
                                            @RequestParam Double nota,
                                            @RequestParam(required = false) Integer faltas) {
        var matricula = adRepo.findById(idMatricula)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada"));

        matricula.atualizarNota2Bim(nota, faltas);
        adRepo.save(matricula);

        return ResponseEntity.ok(matricula);
    }

    @GetMapping("/matricula/{idMatricula}/situacao")
    public ResponseEntity<?> consultarSituacao(@PathVariable Long idMatricula) {
        var matricula = adRepo.findById(idMatricula)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada"));

        Map<String, Object> response = new HashMap<>();
        response.put("situacao", matricula.getSituacao());
        response.put("nota1Bim", matricula.getNota1Bim());
        response.put("nota2Bim", matricula.getNota2Bim());
        response.put("media", matricula.getMedia());
        response.put("totalFaltas", matricula.getTotalFaltas());
        response.put("aluno", matricula.getAluno().getNome());
        response.put("disciplina", matricula.getDisciplina().getDescricao());

        return ResponseEntity.ok(response);
    }

    @GetMapping("/matriculas")
    public ResponseEntity<?> listarTodasMatriculas() {
        List<AlunoDisciplina> matriculas = adRepo.findAll();

        // Retorna informações simplificadas para debug
        List<Map<String, Object>> resultado = matriculas.stream()
                .map(m -> {
                    Map<String, Object> info = new HashMap<>();
                    info.put("id", m.getId());
                    info.put("alunoId", m.getAluno().getId());
                    info.put("alunoNome", m.getAluno().getNome());
                    info.put("disciplinaId", m.getDisciplina().getId());
                    info.put("disciplinaNome", m.getDisciplina().getDescricao());
                    info.put("matriculado", m.getMatriculado());
                    info.put("situacao", m.getSituacao());
                    info.put("nota1Bim", m.getNota1Bim());
                    info.put("nota2Bim", m.getNota2Bim());
                    return info;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(resultado);
    }

    @PutMapping("/matricula/{idMatricula}/notas-completas")
    @Transactional
    public ResponseEntity<?> lancarNotasCompletas(@PathVariable Long idMatricula,
                                                  @RequestParam Double nota1,
                                                  @RequestParam(required = false) Integer faltas1,
                                                  @RequestParam Double nota2,
                                                  @RequestParam(required = false) Integer faltas2) {
        try {
            var matricula = adRepo.findById(idMatricula)
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrícula não encontrada"));

            // Atualiza manualmente
            matricula.setNota1Bim(nota1);
            matricula.setFaltas1Bim(faltas1);
            matricula.setNota2Bim(nota2);
            matricula.setFaltas2Bim(faltas2);

            // Chama o cálculo manualmente
            matricula.calcularSituacao();

            adRepo.save(matricula);

            return ResponseEntity.ok(matricula);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro ao lançar notas: " + e.getMessage());
        }
    }
}