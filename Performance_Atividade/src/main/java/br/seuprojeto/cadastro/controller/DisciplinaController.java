package br.seuprojeto.cadastro.controller;

import br.seuprojeto.cadastro.repository.AlunoDisciplinaRepository;
import org.springframework.web.bind.annotation.*;
import br.seuprojeto.cadastro.domain.*;
import br.seuprojeto.cadastro.repository.DisciplinaRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/disciplina")
@CrossOrigin(origins = "*")
public class DisciplinaController {

    private final DisciplinaRepository repo;
    private final AlunoDisciplinaRepository adRepo;

    public DisciplinaController(DisciplinaRepository repo, AlunoDisciplinaRepository adRepo) {
        this.repo = repo;
        this.adRepo = adRepo;
    }

    // ================================
    // Cadastrar disciplina
    // ================================
    @PostMapping
    public Disciplina cadastrar(@RequestBody Disciplina d) {
        return repo.save(d);
    }

    // ================================
    // Atualizar disciplina (por ID)
    // ================================
    @PutMapping("/{id}")
    public Disciplina atualizar(@PathVariable Long id, @RequestBody Disciplina d) {
        Disciplina atual = repo.findById(id).orElseThrow();
        atual.setCodigo(d.getCodigo());
        atual.setDescricao(d.getDescricao());
        atual.setEmenta(d.getEmenta());
        atual.setProfessor(d.getProfessor());
        return repo.save(atual);
    }

    // ================================
    // Listar todas as disciplinas
    // ================================
    @GetMapping("/todas")
    public List<Disciplina> todas() {
        return repo.findAll();
    }

    // ================================
    // Buscar disciplina por ID
    // ================================
    @GetMapping("/{id}")
    public Disciplina buscarPorId(@PathVariable Long id) {
        return repo.findById(id).orElse(null);
    }

    // ================================
    // Buscar disciplina por CÓDIGO
    // ================================
    @GetMapping("/codigo/{codigo}")
    public Disciplina buscarPorCodigo(@PathVariable String codigo) {
        return repo.findByCodigo(codigo).orElse(null);
    }

    // ================================
    // Alunos matriculados na disciplina ← MÉTODO ATUALIZADO
    // ================================
    @GetMapping("/{idDisciplina}/matriculados")
    public List<?> matriculados(@PathVariable Long idDisciplina) {
        // Use o método corrigido passando true como parâmetro
        List<AlunoDisciplina> matriculas = adRepo.findAllByDisciplinaIdAndMatriculado(idDisciplina, true);

        return matriculas.stream()
                .map(AlunoDisciplina::getAluno)
                .collect(Collectors.toList());
    }
}

