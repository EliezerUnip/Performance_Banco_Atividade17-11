package br.seuprojeto.cadastro.dto;

public class PresencaDTO {
    private Long alunoId;
    private Boolean falta;

    public Long getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(Long alunoId) {
        this.alunoId = alunoId;
    }

    public Boolean getFalta() {
        return falta;
    }

    public void setFalta(Boolean falta) {
        this.falta = falta;
    }
}
