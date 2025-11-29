package br.seuprojeto.cadastro.controller;

import br.seuprojeto.cadastro.dto.BoletimDisciplinaDTO;
import br.seuprojeto.cadastro.service.AlunoDisciplinaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import br.seuprojeto.cadastro.domain.*;
import br.seuprojeto.cadastro.service.AlunoService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/aluno")
@CrossOrigin(origins = "*")
public class AlunoController {
    private final AlunoService service;
    public AlunoController(AlunoService service){ this.service = service; }

    @PostMapping
    public Aluno cadastrar(@RequestBody Aluno a){ return service.cadastrar(a); }

    @PutMapping
    public Aluno atualizar(@RequestBody Aluno a){ return service.atualizar(a); }

    @GetMapping("/{id}")
    public Aluno buscar(@PathVariable Long id){ return service.buscarPorId(id).orElse(null); }

    @GetMapping("/todos")
    public List<Aluno> listar(){ return service.listarTodos(); }

    @PutMapping("/{idAluno}/disciplina/{idDisciplina}/1bim")
    public Object lancar1(@PathVariable Long idAluno, @PathVariable Long idDisciplina, @RequestBody Map<String,Object> body){
        Double nota = Double.valueOf(body.get("nota1Bim").toString());
        Integer faltas = Integer.valueOf(body.get("faltas1Bim").toString());
        return service.lancar1Bim(idAluno, idDisciplina, nota, faltas);
    }

    @PutMapping("/{idAluno}/disciplina/{idDisciplina}/2bim")
    public Object lancar2(@PathVariable Long idAluno, @PathVariable Long idDisciplina, @RequestBody Map<String,Object> body){
        Double nota = Double.valueOf(body.get("nota2Bim").toString());
        Integer faltas = Integer.valueOf(body.get("faltas2Bim").toString());
        return service.lancar2BimAndCalculate(idAluno, idDisciplina, nota, faltas);
    }

    @GetMapping("/aluno/{id}/boletim")
    public ResponseEntity<?> boletim(@PathVariable Long id) {
        AlunoDisciplinaService adService = null;
        List<BoletimDisciplinaDTO> boletim = adService.getBoletim(id);
        return ResponseEntity.ok(boletim);
    }
}
