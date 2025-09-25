# Todo Backend - API REST para Gerenciamento de Tarefas

Este projeto é uma API REST desenvolvida em Java com Spring Boot para gerenciar tarefas (To-Do List), conforme os requisitos do projeto avaliativo da disciplina de Laboratório de Desenvolvimento Multiplataforma.

## Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Data JPA**
- **PostgreSQL** (produção)
- **H2 Database** (testes)
- **Lombok**
- **Maven**

## Funcionalidades

A API oferece operações CRUD completas para tarefas:

- **Criar tarefa** (POST)
- **Listar todas as tarefas** (GET)
- **Buscar tarefa por ID** (GET)
- **Atualizar tarefa** (PUT)
- **Deletar tarefa** (DELETE)

## Estrutura da Entidade Tarefa

```json
{
  "id": 1,
  "nome": "Nome da tarefa",
  "descricao": "Descrição detalhada",
  "status": "PENDENTE",
  "observacoes": "Observações adicionais",
  "dataCriacao": "2025-09-21T10:30:00",
  "dataAtualizacao": "2025-09-21T10:30:00"
}
```

## Configuração do Ambiente

### Pré-requisitos

- Java 17 ou superior
- Maven 3.6+
- PostgreSQL 12+

### Configuração do Banco de Dados

1. Instale o PostgreSQL
2. Crie um banco de dados:
```sql
CREATE USER springuser WITH PASSWORD 'springpassword';
CREATE DATABASE tododb OWNER springuser;
GRANT ALL PRIVILEGES ON DATABASE tododb TO springuser;
```

3. Configure as credenciais no arquivo `application.properties`

### Executando a Aplicação

```bash
# Clone o repositório
git clone <URL_DO_REPOSITORIO>
cd todo-backend

# Execute a aplicação
mvn spring-boot:run
```

A aplicação estará disponível em `http://localhost:8080`

## Endpoints da API

### Base URL: `http://localhost:8080/api/tarefas`

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET | `/api/tarefas` | Lista todas as tarefas |
| GET | `/api/tarefas/{id}` | Busca tarefa por ID |
| POST | `/api/tarefas` | Cria nova tarefa |
| PUT | `/api/tarefas/{id}` | Atualiza tarefa existente |
| DELETE | `/api/tarefas/{id}` | Remove tarefa |

### Exemplos de Uso

#### Criar Tarefa
```bash
curl -X POST http://localhost:8080/api/tarefas \
-H "Content-Type: application/json" \
-d '{
  "nome": "Estudar Spring Boot",
  "descricao": "Revisar conceitos de REST API",
  "status": "PENDENTE",
  "observacoes": "Prioridade alta"
}'
```

#### Listar Tarefas
```bash
curl http://localhost:8080/api/tarefas
```

#### Atualizar Tarefa
```bash
curl -X PUT http://localhost:8080/api/tarefas/1 \
-H "Content-Type: application/json" \
-d '{
  "nome": "Estudar Spring Boot",
  "descricao": "Revisar conceitos de REST API",
  "status": "CONCLUIDA",
  "observacoes": "Finalizado com sucesso"
}'
```

## Testes

O projeto inclui testes unitários e de integração:

```bash
# Executar todos os testes
mvn test

# Executar apenas testes unitários
mvn test -Dtest="*Test"

# Executar apenas testes de integração
mvn test -Dtest="*IntegrationTest"
```

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/example/todobackend/
│   │   ├── controller/          # Controladores REST
│   │   ├── model/              # Entidades JPA
│   │   ├── repository/         # Repositórios de dados
│   │   ├── service/            # Lógica de negócios
│   │   └── TodoBackendApplication.java
│   └── resources/
│       ├── application.properties
│       └── application-test.properties
└── test/
    └── java/com/example/todobackend/
        ├── controller/         # Testes de integração
        └── service/           # Testes unitários
```

## Contribuição

Este projeto foi desenvolvido como parte do projeto avaliativo da disciplina de Laboratório de Desenvolvimento Multiplataforma do 6º semestre de DSM da FATEC Franca.

## Autor

[Fabio Antimo Modesto Salvatore ]
[Gabriel Abramovick Bortoliero de Souza]

