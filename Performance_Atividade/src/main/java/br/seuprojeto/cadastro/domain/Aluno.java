package br.seuprojeto.cadastro.domain;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Aluno {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false)
    private String nome;
    @Column(nullable=false, unique=true)
    private String cpf;
    @Column(nullable=false, unique=true)
    private String ra;
    private Integer anoIngresso;
    private Integer periodoAtual;
}
