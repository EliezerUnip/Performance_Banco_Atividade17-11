package br.seuprojeto.cadastro.domain;

import jakarta.persistence.*;
import lombok.*;
import br.seuprojeto.cadastro.enums.Situacao;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AlunoDisciplina {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Aluno aluno;
    @ManyToOne
    private Disciplina disciplina;
    private Double nota1Bim;
    private Double nota2Bim;
    private Integer faltas1Bim;
    private Integer faltas2Bim;
    private Boolean matriculado = true;
    @Enumerated(EnumType.STRING)
    private Situacao situacao = Situacao.EM_CURSO;

    public void calcularSituacao() {
        if (!Boolean.TRUE.equals(this.matriculado)) {
            this.situacao = null;
            return;
        }

        if (this.nota1Bim == null || this.nota2Bim == null) {
            this.situacao = Situacao.EM_CURSO;
            return;
        }

        Double media = (this.nota1Bim + this.nota2Bim) / 2;

        Integer totalFaltas = (this.faltas1Bim != null ? this.faltas1Bim : 0) +
                (this.faltas2Bim != null ? this.faltas2Bim : 0);

        Integer TOTAL_AULAS_BIMESTRE = 40;
        Double PERCENTUAL_FALTAS_MAXIMO = 0.25;
        Double MEDIA_APROVACAO = 7.0;
        Double MEDIA_RECUPERACAO = 4.0;

        Integer totalAulasPermitidas = (int) (TOTAL_AULAS_BIMESTRE * 2 * PERCENTUAL_FALTAS_MAXIMO);

        if (totalFaltas > totalAulasPermitidas) {
            this.situacao = Situacao.REPROVADO_FALTAS;
            return;
        }

        if (media >= MEDIA_APROVACAO) {
            this.situacao = Situacao.APROVADO;
        } else if (media >= MEDIA_RECUPERACAO) {
            this.situacao = Situacao.RECUPERACAO;
        } else {
            this.situacao = Situacao.REPROVADO_NOTA;
        }
    }

    public void atualizarNota1Bim(Double nota, Integer faltas) {
        this.nota1Bim = nota;
        this.faltas1Bim = faltas;
        this.calcularSituacao(); // Calcula automaticamente
    }

    public void atualizarNota2Bim(Double nota, Integer faltas) {
        this.nota2Bim = nota;
        this.faltas2Bim = faltas;
        this.calcularSituacao(); // Calcula automaticamente
    }

    public Double getMedia() {
        if (this.nota1Bim == null || this.nota2Bim == null) return null;
        return (this.nota1Bim + this.nota2Bim) / 2;
    }

    public Integer getTotalFaltas() {
        return (this.faltas1Bim != null ? this.faltas1Bim : 0) +
                (this.faltas2Bim != null ? this.faltas2Bim : 0);
    }
}
