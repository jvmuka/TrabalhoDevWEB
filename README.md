# Trabalho 01 - Desenvolvimento Web

API REST em Java/Spring para gerenciamento de **pagamentos de mensalistas em jogos de futebol**, desenvolvida seguindo o padrão arquitetural **MVC** com **Spring Boot** e **Spring Data JPA**.

## Tecnologias

- Java 17+ (testado com Java 24)
- Spring Boot 3.4.x
- Spring Web (MVC)
- Spring Data JPA / Hibernate
- Spring Validation (Bean Validation)
- H2 Database (em memória, para desenvolvimento)
- Maven
- Lombok

## Modelo de dados

Duas entidades com relacionamento 1:N (um jogador pode ter vários pagamentos):

```
┌────────────────────────────┐         ┌──────────────────────────────┐
│         jogador            │ 1     N │          pagamento           │
├────────────────────────────┤◄────────┤──────────────────────────────┤
│ cod_jogador  INTEGER (PK)  │         │ cod_pagamento  INTEGER (PK)  │
│ nome         VARCHAR(60)   │         │ ano            SMALLINT      │
│ email        VARCHAR(60)   │         │ mes            TINYINT       │
│ datanasc     DATE          │         │ valor          NUMERIC       │
└────────────────────────────┘         │ cod_jogador    INTEGER (FK)  │
                                       └──────────────────────────────┘
```

O mapeamento JPA usa:
- `@OneToMany(mappedBy = "jogador")` em `Jogador`
- `@ManyToOne` + `@JoinColumn(name = "cod_jogador")` em `Pagamento`

## Estrutura do projeto (padrão MVC)

```
src/main/java/br/edu/eng/pagamentos/
├── PagamentosApplication.java       # Classe principal
├── model/                           # Model  (entidades JPA)
│   ├── Jogador.java
│   └── Pagamento.java
├── repository/                      # Acesso a dados (Spring Data JPA)
│   ├── JogadorRepository.java
│   └── PagamentoRepository.java
├── service/                         # Regras de negócio
│   ├── JogadorService.java
│   └── PagamentoService.java
├── controller/                      # Controller (endpoints REST)
│   ├── JogadorController.java
│   └── PagamentoController.java
├── dto/                             # Objetos de transferência
│   ├── PagamentoRequestDTO.java
│   └── PagamentoResponseDTO.java
└── exception/                       # Tratamento de erros
    ├── ResourceNotFoundException.java
    └── GlobalExceptionHandler.java
```

## Como executar

### Pré-requisitos
- JDK 17+ (compatível com Java 24)

### Rodar a aplicação

O projeto inclui o **Maven Wrapper**, então não é necessário ter o Maven instalado:

```bash
# Linux/macOS
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

Caso tenha o Maven instalado globalmente:
```bash
mvn spring-boot:run
```
A API ficará disponível em `http://localhost:8080`.

### Console H2 (banco em memória)
Acessar `http://localhost:8080/h2-console` com:
- JDBC URL: `jdbc:h2:mem:pagamentosdb`
- Usuário: `sa`
- Senha: *(vazia)*

---

## Descrição da API

Base URL: `http://localhost:8080/api`

### Recursos: **Jogadores**

| Método | Endpoint                          | Descrição                          | Status sucesso |
|--------|-----------------------------------|------------------------------------|----------------|
| GET    | `/api/jogadores`                  | Lista todos os jogadores           | 200 OK         |
| GET    | `/api/jogadores/{id}`             | Busca um jogador pelo código       | 200 OK         |
| POST   | `/api/jogadores`                  | Cria um novo jogador               | 201 Created    |
| PUT    | `/api/jogadores/{id}`             | Atualiza um jogador existente      | 200 OK         |
| DELETE | `/api/jogadores/{id}`             | Remove um jogador                  | 204 No Content |
| GET    | `/api/jogadores/{id}/pagamentos`  | Lista os pagamentos de um jogador  | 200 OK         |

#### Exemplo de payload (POST /api/jogadores)
```json
{
  "nome": "João da Silva",
  "email": "joao@email.com",
  "dataNasc": "1995-04-12"
}
```

#### Exemplo de resposta
```json
{
  "codJogador": 1,
  "nome": "João da Silva",
  "email": "joao@email.com",
  "dataNasc": "1995-04-12"
}
```

---

### Recursos: **Pagamentos**

| Método | Endpoint                  | Descrição                       | Status sucesso |
|--------|---------------------------|---------------------------------|----------------|
| GET    | `/api/pagamentos`         | Lista todos os pagamentos       | 200 OK         |
| GET    | `/api/pagamentos/{id}`    | Busca um pagamento pelo código  | 200 OK         |
| POST   | `/api/pagamentos`         | Registra um novo pagamento      | 201 Created    |
| PUT    | `/api/pagamentos/{id}`    | Atualiza um pagamento existente | 200 OK         |
| DELETE | `/api/pagamentos/{id}`    | Remove um pagamento             | 204 No Content |

#### Exemplo de payload (POST /api/pagamentos)
```json
{
  "ano": 2026,
  "mes": 5,
  "valor": 80.00,
  "codJogador": 1
}
```

#### Exemplo de resposta
```json
{
  "codPagamento": 1,
  "ano": 2026,
  "mes": 5,
  "valor": 80.00,
  "codJogador": 1,
  "nomeJogador": "João da Silva"
}
```

---

## Códigos de erro

| Código | Significado                                     |
|--------|-------------------------------------------------|
| 400    | Requisição inválida (validação falhou)          |
| 404    | Recurso não encontrado                          |
| 500    | Erro interno do servidor                        |

### Exemplo de resposta de erro (400)
```json
{
  "timestamp": "2026-05-12T20:15:00",
  "status": 400,
  "error": "Validation Failed",
  "fields": {
    "email": "Email inválido",
    "nome": "O nome é obrigatório"
  }
}
```

---

## Testando rapidamente com cURL

```bash
# 1) Criar um jogador
curl -X POST http://localhost:8080/api/jogadores \
  -H "Content-Type: application/json" \
  -d '{"nome":"João da Silva","email":"joao@email.com","dataNasc":"1995-04-12"}'

# 2) Registrar um pagamento para esse jogador (id=1)
curl -X POST http://localhost:8080/api/pagamentos \
  -H "Content-Type: application/json" \
  -d '{"ano":2026,"mes":5,"valor":80.00,"codJogador":1}'

# 3) Listar pagamentos do jogador 1
curl http://localhost:8080/api/jogadores/1/pagamentos
```

---

## Autor
Trabalho desenvolvido para a disciplina de **Desenvolvimento Web** — Engenharia de Computação.
