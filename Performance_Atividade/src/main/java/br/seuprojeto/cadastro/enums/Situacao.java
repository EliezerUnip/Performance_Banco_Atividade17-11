package br.seuprojeto.cadastro.enums;

public enum Situacao {
    EM_CURSO,
    APROVADO,
    REPROVADO_NOTA,
    REPROVADO_FALTAS,
    REPROVADO, RECUPERACAO
    // NÃO existe REPROVADO, use REPROVADO_NOTA ou REPROVADO_FALTAS
}
