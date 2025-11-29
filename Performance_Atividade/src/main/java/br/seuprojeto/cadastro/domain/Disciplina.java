package br.seuprojeto.cadastro.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Disciplina {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private Professor professor;
    @Column(nullable=false, unique=true)
    private String codigo;
    @Column(nullable=false)
    private String descricao;
    private String ementa;

    public Disciplina(Long disciplinaId) {
    }
}
