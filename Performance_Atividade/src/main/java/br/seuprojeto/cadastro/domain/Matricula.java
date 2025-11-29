package br.seuprojeto.cadastro.domain;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Aluno aluno;

    @ManyToOne
    private Disciplina disciplina;

    private LocalDate dataMatricula;
    private String situacao; // "MATRICULADO", "APROVADO", etc.

    // getters e setters
}
