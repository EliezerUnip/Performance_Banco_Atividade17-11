package br.seuprojeto.cadastro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling

public class CadastroAlunoApplication {
    public static void main(String[] args) {
        SpringApplication.run(CadastroAlunoApplication.class, args);
    }
}
