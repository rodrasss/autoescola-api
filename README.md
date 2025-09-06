# AutoEscola API (Checkpoint)
NOME DOS INTEGRANTES:
RM 98896 - RODRIGO FERNANDES DOS SANTOS
RM 550610 - FÁBIO HIDEKI KAMIKIHARA
RM 550260 - PEDRO MOURA BARROS
RM 550161 - EDUARDO OSÓRIO FILHO

API REST com Spring Boot para gerenciamento de **Instrutores**, **Alunos** e **Agendamentos**.

## Como rodar
1. Requisitos: Java 17+, Maven.
2. No terminal:
```bash
mvn spring-boot:run
```
- H2 Console: `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:autoescola`)

## Endpoints principais
- `POST /instrutores` – cria instrutor
- `GET /instrutores?page=0&size=10&sort=nome,asc` – lista paginada
- `PUT /instrutores/{id}` – atualiza (nome, telefone, endereço)
- `DELETE /instrutores/{id}` – exclusão lógica

- `POST /alunos` – cria aluno
- `GET /alunos` – lista paginada
- `PUT /alunos/{id}` – atualiza (nome, telefone, endereço)
- `DELETE /alunos/{id}` – exclusão lógica

- `POST /agendamentos` – cria agendamento (1h, 06-21h, seg-sáb, min 30min de antecedência; instrutor opcional)
- `GET /agendamentos` – lista paginada
- `POST /agendamentos/cancelar` – cancela com 24h de antecedência (motivo obrigatório)

## Observações
- Regras de negócio implementadas conforme documento.
- DTOs/VOs/Entidades separados.
- Banco de dados H2 em memória para facilitar correção.
