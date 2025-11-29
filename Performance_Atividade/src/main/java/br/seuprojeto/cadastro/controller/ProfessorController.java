package br.seuprojeto.cadastro.controller;

import br.seuprojeto.cadastro.domain.Professor;
import br.seuprojeto.cadastro.dto.ProfessorDTO;
import br.seuprojeto.cadastro.service.ProfessorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professores")
@CrossOrigin(origins = "*")
public class ProfessorController {

    private final ProfessorService service;

    public ProfessorController(ProfessorService service) {
        this.service = service;
    }

    // POST - Cadastrar
    @PostMapping
    public Professor cadastrar(@RequestBody ProfessorDTO dto) {
        return service.cadastrar(dto);
    }

    // GET - Listar todos
    @GetMapping
    public List<Professor> listar() {
        return service.listarTodos();
    }

    // GET - Buscar por ID
    @GetMapping("/{id}")
    public Professor buscar(@PathVariable Long id) {
        return service.buscarPorId(id);
    }

    // PUT - Atualizar
    @PutMapping("/{id}")
    public Professor atualizar(@PathVariable Long id, @RequestBody ProfessorDTO dto) {
        return service.atualizar(id, dto);
    }

    // DELETE - Excluir
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletar(id);
    }
}

