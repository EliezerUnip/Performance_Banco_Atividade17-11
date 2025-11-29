package br.seuprojeto.cadastro.dto;

public class BoletimDisciplinaDTO {
    private Long disciplinaId;
    private String disciplinaDescricao;
    private Double nota1;
    private Double nota2;
    private Integer faltasTotal;
    private Double mediaFinal;
    private Double frequencia;
    private String situacao;
    private Boolean matriculado;

    public Long getDisciplinaId() {
        return disciplinaId;
    }

    public void setDisciplinaId(Long disciplinaId) {
        this.disciplinaId = disciplinaId;
    }

    public String getDisciplinaDescricao() {
        return disciplinaDescricao;
    }

    public void setDisciplinaDescricao(String disciplinaDescricao) {
        this.disciplinaDescricao = disciplinaDescricao;
    }

    public Double getNota1() {
        return nota1;
    }

    public void setNota1(Double nota1) {
        this.nota1 = nota1;
    }

    public Double getNota2() {
        return nota2;
    }

    public void setNota2(Double nota2) {
        this.nota2 = nota2;
    }

    public Integer getFaltasTotal() {
        return faltasTotal;
    }

    public void setFaltasTotal(Integer faltasTotal) {
        this.faltasTotal = faltasTotal;
    }

    public Double getMediaFinal() {
        return mediaFinal;
    }

    public void setMediaFinal(Double mediaFinal) {
        this.mediaFinal = mediaFinal;
    }

    public Double getFrequencia() {
        return frequencia;
    }

    public void setFrequencia(Double frequencia) {
        this.frequencia = frequencia;
    }

    public String getSituacao() {
        return situacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public Boolean getMatriculado() {
        return matriculado;
    }

    public void setMatriculado(Boolean matriculado) {
        this.matriculado = matriculado;
    }
}
