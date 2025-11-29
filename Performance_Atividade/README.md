# Backend - Spring Boot (Cadastro Aluno)

## Como rodar
1. Configure seu PostgreSQL e ajuste `src/main/resources/application.properties`.
2. Build: `mvn clean package`
3. Rodar: `mvn spring-boot:run`
4. Swagger UI disponível em: http://localhost:8080/swagger-ui/index.html

Observações:
- Projeto mínimo funcional cobrindo entidades, repositórios, serviços e controllers solicitados.
- Ajuste a regra de presença no serviço `AlunoService.lancar2BimAndCalculate` com base no número total de aulas para cálculo correto.
