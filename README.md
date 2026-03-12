# Worker Contracts API

API REST para gerenciamento de contratos de hora de trabalhadores, desenvolvida com Spring Boot e banco de dados em memória H2.

> **Projeto de estudo:** Este projeto foi desenvolvido com fins de aprendizagem, com o objetivo de praticar conceitos de Spring Boot, JPA, arquitetura em camadas e construção de APIs REST.

## Sumário

- [Sobre o Projeto](#sobre-o-projeto)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Modelo de Domínio](#modelo-de-domínio)
- [Pré-requisitos](#pré-requisitos)
- [Como Executar](#como-executar)
- [Endpoints](#endpoints)
- [Dados de Exemplo](#dados-de-exemplo)
- [Console H2](#console-h2)
- [Estrutura do Projeto](#estrutura-do-projeto)

---

## Sobre o Projeto

Worker Contracts é uma API REST que permite consultar a renda mensal de um trabalhador com base em seu salário-base e nos contratos de hora trabalhada registrados para um determinado mês e ano.

**Regra de negócio principal:** A renda de um trabalhador em um dado mês/ano é calculada como:

```
renda = salário_base + Σ(valor_hora × horas) para todos os contratos do mês/ano
```

---

## Tecnologias

| Tecnologia          | Versão  |
|---------------------|---------|
| Java                | 21      |
| Spring Boot         | 4.0.3   |
| Spring Data JPA     | -       |
| Spring Web MVC      | -       |
| H2 Database         | Runtime |
| Maven               | Wrapper |

---

## Arquitetura

O projeto segue uma arquitetura em camadas:

```
controller   →   repository   →   entities
     ↓
    dto
```

- **Controller:** Recebe as requisições HTTP e retorna as respostas via DTOs.
- **Repository:** Interfaces Spring Data JPA para acesso ao banco.
- **Entities:** Modelo de domínio mapeado com JPA/Hibernate.
- **DTO:** Objetos de transferência de dados para as respostas da API.
- **Config:** Configuração de seed de dados ao inicializar a aplicação.

---

## Modelo de Domínio

```
Department (1) ────── (N) Worker (1) ────── (N) HourContract
                            │
                       WorkerLevel
                    (JUNIOR | MID_LEVEL | SENIOR)
```

### Entidades

#### Department

| Campo | Tipo   | Descrição              |
|-------|--------|------------------------|
| id    | Long   | Identificador único    |
| name  | String | Nome do departamento   |

#### Worker

| Campo      | Tipo        | Descrição                         |
|------------|-------------|-----------------------------------|
| id         | Long        | Identificador único               |
| name       | String      | Nome do trabalhador               |
| level      | WorkerLevel | Nível: JUNIOR, MID_LEVEL, SENIOR  |
| baseSalary | Double      | Salário base mensal               |
| department | Department  | Departamento ao qual pertence     |
| contracts  | List        | Contratos de hora do trabalhador  |

#### HourContract

| Campo        | Tipo      | Descrição                       |
|--------------|-----------|---------------------------------|
| id           | Long      | Identificador único             |
| date         | LocalDate | Data do contrato                |
| valuePerHour | Double    | Valor por hora contratado       |
| hours        | Integer   | Quantidade de horas trabalhadas |
| worker       | Worker    | Trabalhador vinculado           |

---

## Pré-requisitos

- Java 21+
- Maven (ou utilize o wrapper `./mvnw` incluído no projeto)

---

## Como Executar

**1. Clone o repositório:**
```bash
git clone <url-do-repositorio>
cd worker-contracts
```

**2. Execute com o Maven Wrapper:**

Linux/macOS:
```bash
./mvnw spring-boot:run
```

Windows:
```bash
mvnw.cmd spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

> Ao iniciar, a aplicação popula automaticamente o banco com dados de exemplo via `SeedingConfig`.

---

## Endpoints

### Consultar renda mensal de um trabalhador

```
GET /workers/{id}/income/{month}/{year}
```

**Parâmetros de path:**

| Parâmetro | Tipo    | Descrição             |
|-----------|---------|-----------------------|
| id        | Long    | ID do trabalhador     |
| month     | Integer | Mês (1–12)            |
| year      | Integer | Ano                   |

**Resposta de sucesso (`200 OK`):**

```json
{
  "name": "John Doe",
  "department": "Engineering",
  "income": 3540.0
}
```

**Exemplo de requisição:**

```bash
curl http://localhost:8080/workers/1/income/8/2018
```

---

## Dados de Exemplo

Ao iniciar a aplicação, o seguinte conjunto de dados é carregado automaticamente:

| Entidade    | Dados                                                              |
|-------------|--------------------------------------------------------------------|
| Department  | Engineering                                                        |
| Worker      | John Doe — MID_LEVEL — Salário base: R$ 1.200,00                  |
| Contrato 1  | 20/08/2018 — R$ 50,00/h × 20h = R$ 1.000,00                      |
| Contrato 2  | 13/08/2018 — R$ 30,00/h × 18h = R$ 540,00                        |
| Contrato 3  | 25/08/2018 — R$ 80,00/h × 10h = R$ 800,00                        |

**Renda esperada para John Doe em agosto/2018:**
```
1200 + 1000 + 540 + 800 = R$ 3.540,00
```

Requisição de exemplo:
```bash
curl http://localhost:8080/workers/1/income/8/2018
```

---

## Console H2

O banco de dados em memória H2 pode ser acessado via browser durante a execução da aplicação:

- **URL:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:testdb`
- **Usuário:** `sa`
- **Senha:** *(vazia)*

---

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/org/app/workercontracts/
│   │   ├── WorkerContractsApplication.java   # Classe principal
│   │   ├── config/
│   │   │   └── SeedingConfig.java            # Seed de dados iniciais
│   │   ├── controller/
│   │   │   └── WorkerController.java         # Endpoints REST
│   │   ├── dto/
│   │   │   └── WorkerIncomeDTO.java          # DTO de resposta
│   │   ├── entities/
│   │   │   ├── Department.java
│   │   │   ├── HourContract.java
│   │   │   ├── Worker.java
│   │   │   └── WorkerLevel.java              # Enum de nível
│   │   └── repository/
│   │       ├── DepartmentRepository.java
│   │       └── WorkerRepository.java
│   └── resources/
│       └── application.properties
```
