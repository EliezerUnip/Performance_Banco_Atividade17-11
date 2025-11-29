package br.seuprojeto.cadastro.service;

import br.seuprojeto.cadastro.domain.AlunoDisciplina;
import br.seuprojeto.cadastro.dto.BoletimDisciplinaDTO;
import br.seuprojeto.cadastro.enums.Situacao;
import br.seuprojeto.cadastro.repository.AlunoDisciplinaRepository;
import br.seuprojeto.cadastro.repository.AulasDadasPresencasRepository;
import br.seuprojeto.cadastro.repository.AulasDadasRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AlunoDisciplinaService {

    @Autowired
    private AlunoDisciplinaRepository adRepo;
    @Autowired private AulasDadasRepository aulaRepo;
    @Autowired private AulasDadasPresencasRepository presRepo;

    private static final double MEDIA_MINIMA = 6.0;
    private static final double FREQUENCIA_MINIMA = 25.0;

    public AlunoDisciplina update1Bim(Long alunoId, Long disciplinaId, Double nota, Integer faltas) {
        var ad = adRepo.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId)
                .orElseThrow(() -> new EntityNotFoundException("Matrícula não encontrada"));
        ad.setNota1Bim(nota);
        ad.setFaltas1Bim(faltas);
        return adRepo.save(ad);
    }

    public AlunoDisciplina update2BimAndCalculate(Long alunoId, Long disciplinaId, Double nota2, Integer faltas2) {
        var ad = adRepo.findByAlunoIdAndDisciplinaId(alunoId, disciplinaId)
                .orElseThrow(() -> new EntityNotFoundException("Matrícula não encontrada"));

        ad.setNota2Bim(nota2);
        ad.setFaltas2Bim(faltas2);

        Double n1 = ad.getNota1Bim();
        Double n2 = ad.getNota2Bim();
        if (n1 == null || n2 == null) {
            ad.setSituacao(Situacao.valueOf(Situacao.EM_CURSO.name()));
            ad.setMatriculado(true);
            return adRepo.save(ad);
        }

        double media = (n1 + n2) / 2.0;
        long totalAulas = aulaRepo.countByDisciplinaId(disciplinaId);
        long faltas = presRepo.countFaltasByAlunoAndDisciplina(alunoId, disciplinaId);
        long presencas = Math.max(0, totalAulas - faltas);
        double frequenciaPercent = totalAulas == 0 ? 100.0 : ((double) presencas / totalAulas) * 100.0;

        if (media >= MEDIA_MINIMA && frequenciaPercent >= FREQUENCIA_MINIMA) {
            ad.setSituacao(Situacao.valueOf(Situacao.APROVADO.name()));
            ad.setMatriculado(false);
        } else {
            ad.setSituacao(Situacao.valueOf(Situacao.REPROVADO.name()));
            ad.setMatriculado(true);
        }

        return adRepo.save(ad);
    }

    public List<BoletimDisciplinaDTO> getBoletim(Long alunoId) {
        var matriculas = adRepo.findAllByAlunoId(alunoId);
        List<BoletimDisciplinaDTO> boletim = new ArrayList<>();
        for (var ad : matriculas) {
            var dto = new BoletimDisciplinaDTO();
            dto.setDisciplinaId(ad.getDisciplina().getId());
            dto.setDisciplinaDescricao(ad.getDisciplina().getDescricao());
            dto.setNota1(ad.getNota1Bim());
            dto.setNota2(ad.getNota2Bim());
            int f1 = ad.getFaltas1Bim() == null ? 0 : ad.getFaltas1Bim();
            int f2 = ad.getFaltas2Bim() == null ? 0 : ad.getFaltas2Bim();
            dto.setFaltasTotal(f1 + f2);
            if (ad.getNota1Bim() != null && ad.getNota2Bim() != null) {
                dto.setMediaFinal((ad.getNota1Bim() + ad.getNota2Bim()) / 2.0);
            }
            long totalAulas = aulaRepo.countByDisciplinaId(ad.getDisciplina().getId());
            long faltas = presRepo.countFaltasByAlunoAndDisciplina(alunoId, ad.getDisciplina().getId());
            long presencas = Math.max(0, totalAulas - faltas);
            dto.setFrequencia(totalAulas == 0 ? 100.0 : ((double) presencas / totalAulas) * 100.0);
            dto.setSituacao(String.valueOf(ad.getSituacao()));
            dto.setMatriculado(ad.getMatriculado());
            boletim.add(dto);
        }
        return boletim;
    }
}
