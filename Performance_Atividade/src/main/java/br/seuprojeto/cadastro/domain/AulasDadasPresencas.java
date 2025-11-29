package br.seuprojeto.cadastro.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AulasDadasPresencas {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private AulasDadas aulaDada;
    @ManyToOne
    private Aluno aluno;
    private Boolean falta;
}
