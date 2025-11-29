package br.seuprojeto.cadastro.service;

import br.seuprojeto.cadastro.domain.Professor;
import br.seuprojeto.cadastro.dto.ProfessorDTO;
import br.seuprojeto.cadastro.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfessorService {

    private final ProfessorRepository repo;

    public ProfessorService(ProfessorRepository repo) {
        this.repo = repo;
    }

    public Professor cadastrar(ProfessorDTO dto) {
        Professor p = new Professor();
        p.setMatricula(dto.matricula());
        p.setNome(dto.nome());
        p.setCpf(dto.cpf());
        return repo.save(p);
    }

    public List<Professor> listarTodos() {
        return repo.findAll();
    }

    public Professor buscarPorId(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Professor não encontrado"));
    }

    public Professor atualizar(Long id, ProfessorDTO dto) {
        Professor p = buscarPorId(id);

        p.setMatricula(dto.matricula());
        p.setNome(dto.nome());
        p.setCpf(dto.cpf());

        return repo.save(p);
    }

    public void deletar(Long id) {
        repo.deleteById(id);
    }
}


