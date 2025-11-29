package br.seuprojeto.cadastro.service;

import org.springframework.stereotype.Service;
import br.seuprojeto.cadastro.repository.AlunoRepository;
import br.seuprojeto.cadastro.repository.AlunoDisciplinaRepository;
import br.seuprojeto.cadastro.repository.DisciplinaRepository;
import br.seuprojeto.cadastro.domain.*;
import br.seuprojeto.cadastro.enums.Situacao;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {
    private final AlunoRepository alunoRepo;
    private final AlunoDisciplinaRepository adRepo;
    private final DisciplinaRepository discRepo;

    public AlunoService(AlunoRepository alunoRepo, AlunoDisciplinaRepository adRepo, DisciplinaRepository discRepo) {
        this.alunoRepo = alunoRepo;
        this.adRepo = adRepo;
        this.discRepo = discRepo;
    }

    public Aluno cadastrar(Aluno a){ return alunoRepo.save(a); }
    public Aluno atualizar(Aluno a){ return alunoRepo.save(a); }
    public Optional<Aluno> buscarPorId(Long id){ return alunoRepo.findById(id); }
    public List<Aluno> listarTodos(){ return alunoRepo.findAll(); }

    @Transactional
    public AlunoDisciplina lancar1Bim(Long alunoId, Long disciplinaId, Double nota, Integer faltas){
        AlunoDisciplina ad = adRepo.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId)
                .orElseGet(() -> {
                    AlunoDisciplina n = new AlunoDisciplina();
                    n.setAluno(alunoRepo.findById(alunoId).orElseThrow());
                    n.setDisciplina(discRepo.findById(disciplinaId).orElseThrow());
                    return n;
                });
        ad.setNota1Bim(nota);
        ad.setFaltas1Bim(faltas);
        adRepo.save(ad);
        return ad;
    }

    @Transactional
    public AlunoDisciplina lancar2BimAndCalculate(Long alunoId, Long disciplinaId, Double nota, Integer faltas){
        AlunoDisciplina ad = adRepo.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId)
                .orElseThrow();
        ad.setNota2Bim(nota);
        ad.setFaltas2Bim(faltas);
        // calcular média e situação
        double nota1 = ad.getNota1Bim() == null ? 0.0 : ad.getNota1Bim();
        double nota2 = ad.getNota2Bim() == null ? 0.0 : ad.getNota2Bim();
        double media = (nota1 + nota2) / 2.0;
        int faltasTot = (ad.getFaltas1Bim() == null ? 0 : ad.getFaltas1Bim()) + (ad.getFaltas2Bim() == null ? 0 : ad.getFaltas2Bim());
        // presence rule: minimum 25% presence -> interpreting as max 75% absences. Without total classes we approximate by presences count: here we assume threshold of faltasTot <= 0.75 * totalAulas (not available). We'll use simple rule: faltasTot <=  (0) => keep enrolled (this is placeholder).
        if(media >= 6.0 && faltasTot <= 9999){ // placeholder presence rule, adjust with total classes
            ad.setSituacao(Situacao.APROVADO);
            ad.setMatriculado(false);
        } else {
            ad.setSituacao(Situacao.REPROVADO);
            ad.setMatriculado(true);
        }
        adRepo.save(ad);
        return ad;
    }

    public AlunoDisciplina matricular(Long alunoId, Long disciplinaId) {
        var aluno = alunoRepo.findById(alunoId).orElseThrow(() -> new RuntimeException("Aluno não encontrado"));
        var disc = discRepo.findById(disciplinaId).orElseThrow(() -> new RuntimeException("Disciplina não encontrada"));

        // se já existe, reativa
        var existing = adRepo.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId);
        if(existing.isPresent()){
            AlunoDisciplina ad = existing.get();
            ad.setMatriculado(true);
            return adRepo.save(ad);
        }

        AlunoDisciplina ad = new AlunoDisciplina();
        ad.setAluno(aluno);
        ad.setDisciplina(disc);
        ad.setMatriculado(true);
        ad.setSituacao(null); // começa em curso
        return adRepo.save(ad);
    }

    public AlunoDisciplina desmatricular(Long alunoId, Long disciplinaId) {
        var ad = adRepo.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId)
                .orElseThrow(() -> new RuntimeException("Matricula não encontrada"));
        ad.setMatriculado(false);
        return adRepo.save(ad);
    }

    public List<AlunoDisciplina> listarPorAluno(Long alunoId){
        return adRepo.findAll().stream().filter(x->x.getAluno().getId().equals(alunoId)).toList(); // ou criar query no repo
    }
}
