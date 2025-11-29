package br.seuprojeto.cadastro.controller;

import org.springframework.web.bind.annotation.*;
import br.seuprojeto.cadastro.domain.*;
import br.seuprojeto.cadastro.repository.AulasDadasRepository;
import br.seuprojeto.cadastro.repository.AulasDadasPresencasRepository;
import br.seuprojeto.cadastro.repository.AlunoRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
    @RequestMapping("/api/aula")
    @CrossOrigin(origins = "*")
    public class AulaController {
        private final AulasDadasRepository aulasRepo;
        private final AulasDadasPresencasRepository presRepo;
        private final AlunoRepository alunoRepo;
        public AulaController(AulasDadasRepository aulasRepo, AulasDadasPresencasRepository presRepo, AlunoRepository alunoRepo){
            this.aulasRepo = aulasRepo;
            this.presRepo = presRepo;
            this.alunoRepo = alunoRepo;
        }

    @PostMapping("/registrarPresencas/{idAulaDada}")
    public List<AulasDadasPresencas> registrarPresencas(
            @PathVariable Long idAulaDada,
            @RequestBody List<Map<String, Object>> lista) {

        var aula = aulasRepo.findById(idAulaDada)
                .orElseThrow(() -> new RuntimeException("Aula não encontrada"));

        for (Map<String, Object> item : lista) {

            Long alunoId = Long.valueOf(item.get("alunoId").toString());
            var aluno = alunoRepo.findById(alunoId)
                    .orElseThrow(() -> new RuntimeException("Aluno não encontrado"));

            Boolean falta;

            // Aceita "presente" OU "falta" dependendo do JSON
            if (item.containsKey("falta")) {
                falta = Boolean.valueOf(item.get("falta").toString());
            } else if (item.containsKey("presente")) {
                // presente -> invertendo para falta
                falta = !Boolean.valueOf(item.get("presente").toString());
            } else {
                throw new RuntimeException("JSON deve conter 'falta' ou 'presente'");
            }

            AulasDadasPresencas p = new AulasDadasPresencas();
            p.setAulaDada(aula);
            p.setAluno(aluno);
            p.setFalta(falta);

            presRepo.save(p);
        }

        return presRepo.findAll();
    }

    @PostMapping("/cadastrar")
    public AulasDadas cadastrarAula(@RequestBody Map<String, Object> body) {

        Long disciplinaId = Long.valueOf(body.get("disciplinaId").toString());
        LocalDate data = LocalDate.parse(body.get("data").toString());
        String observacoes = body.containsKey("observacoes") ? body.get("observacoes").toString() : "";

        AulasDadas aula = new AulasDadas();
        aula.setDisciplina(new Disciplina(disciplinaId)); // precisa ter construtor id-only
        aula.setData(data);
        aula.setObservacoes(observacoes);

        return aulasRepo.save(aula);
    }
}
