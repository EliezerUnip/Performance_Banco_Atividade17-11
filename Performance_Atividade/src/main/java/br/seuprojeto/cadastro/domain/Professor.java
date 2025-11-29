package br.seuprojeto.cadastro.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Professor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable=false, unique=true)
    private String matricula;
    @Column(nullable=false)
    private String nome;
    @Column(nullable=false, unique=true)
    private String cpf;
}
