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

3. Configure as credenciais no arquivo `application.properties` (ou `application-test.properties` para testes).

### Configuração do Lombok na IDE (Eclipse)

Para que o Lombok funcione corretamente na sua IDE e gere os métodos (getters, setters, construtores), siga estes passos:

1.  **Feche o Eclipse.**
2.  Localize o arquivo `lombok.jar` no seu repositório Maven local (geralmente em `C:\Users\SEU_USUARIO\.m2\repository\org\projectlombok\lombok\VERSAO_DO_LOMBOK\lombok-VERSAO_DO_LOMBOK.jar`).
3.  Execute o `lombok.jar` (dê um duplo clique ou execute via linha de comando `java -jar lombok.jar`). Ele deve abrir uma pequena janela.
4.  Nessa janela, selecione a instalação do seu Eclipse e clique em "Install/Update".
5.  **Reinicie o Eclipse.**

### Configuração do Projeto no Eclipse

1.  No Eclipse, clique com o botão direito no seu projeto (`todo-backend`).
2.  Vá em `Maven > Update Project...` e marque `Force Update of Snapshots/Releases`. Clique em "OK".
3.  Depois, vá em `Project > Clean...` e selecione seu projeto. Clique em "Clean".
4.  **Verifique as configurações do compilador Java:**
    *   Clique com o botão direito no projeto > `Properties > Java Compiler`.
    *   Certifique-se de que "Compiler compliance level" esteja definido para `17`.
    *   Vá em `Properties > Java Build Path > Libraries`.
    *   Verifique se o "JRE System Library" está apontando para um JDK 17.

### Executando a Aplicação

```bash
# Clone o repositório (se ainda não o fez)
git clone <URL_DO_REPOSITORIO>
cd todo-backend

# Compile e instale o projeto (após qualquer alteração no pom.xml ou código)
mvn clean install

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

### Exemplos de Uso (PowerShell)

#### 1. Criar Tarefa (POST)

```powershell
$body = @{
    nome = "Comprar Leite"
    descricao = "Leite integral"
    status = "PENDENTE"
    observacoes = "Mercado"
} | ConvertTo-Json

Invoke-RestMethod -Uri http://localhost:8080/api/tarefas -Method Post -Headers @{"Content-Type"="application/json"} -Body $body
```

**Outros exemplos de POST:**

*   **Com Descrição e Observações Vazias:**
    ```powershell
    $body = @{ nome = "Agendar Consulta"; descricao = ""; status = "PENDENTE"; observacoes = "" } | ConvertTo-Json
    Invoke-RestMethod -Uri http://localhost:8080/api/tarefas -Method Post -Headers @{"Content-Type"="application/json"} -Body $body
    ```
*   **Com Status Diferente:**
    ```powershell
    $body = @{ nome = "Revisar Relatório"; descricao = "Relatório anual"; status = "EM_ANDAMENTO"; observacoes = "Prioridade alta" } | ConvertTo-Json
    Invoke-RestMethod -Uri http://localhost:8080/api/tarefas -Method Post -Headers @{"Content-Type"="application/json"} -Body $body
    ```
*   **Tentativa sem 'nome' (deve falhar com erro 400/500):**
    ```powershell
    $body = @{ descricao = "Tarefa sem nome"; status = "PENDENTE"; observacoes = "" } | ConvertTo-Json
    Invoke-RestMethod -Uri http://localhost:8080/api/tarefas -Method Post -Headers @{"Content-Type"="application/json"} -Body $body
    ```

#### 2. Listar Todas as Tarefas (GET)

```powershell
Invoke-RestMethod -Uri http://localhost:8080/api/tarefas -Method Get
```

#### 3. Buscar Tarefa por ID (GET)

```powershell
Invoke-RestMethod -Uri http://localhost:8080/api/tarefas/1 -Method Get # Substitua '1' pelo ID de uma tarefa existente
```

#### 4. Atualizar Tarefa (PUT)

```powershell
$body = @{
    nome = "Comprar Pão"
    descricao = "Pão francês integral"
    status = "CONCLUIDA"
    observacoes = "Padaria da esquina"
} | ConvertTo-Json

Invoke-RestMethod -Uri http://localhost:8080/api/tarefas/1 -Method Put -Headers @{"Content-Type"="application/json"} -Body $body # Substitua '1' pelo ID da tarefa a ser atualizada
```

#### 5. Deletar Tarefa (DELETE)

```powershell
Invoke-RestMethod -Uri http://localhost:8080/api/tarefas/2 -Method Delete # Substitua '2' pelo ID da tarefa a ser deletada
```

## Testes

O projeto inclui testes unitários e de integração. Para executá-los:

```bash
# Executar todos os testes
mvn test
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

## Solução de Problemas Comuns

### 1. `mvn` não é reconhecido no Windows

*   **Causa:** Variáveis de ambiente `M2_HOME` e/ou `Path` não configuradas corretamente.
*   **Solução:** Verifique se `JAVA_HOME` aponta para o JDK, crie `M2_HOME` apontando para o diretório raiz do Maven (ex: `C:\Program Files\apache-maven-3.9.11`) e adicione `%M2_HOME%\bin` à sua variável `Path` do sistema. Lembre-se de abrir um **novo** terminal após as alterações.

### 2. `not-null property references a null or transient value : com.example.todobackend.model.Tarefa.nome` (Erro 500 ao criar tarefa)

*   **Causa:** O JSON enviado na requisição não está sendo corretamente mapeado para o objeto `Tarefa` no Spring Boot, resultando em campos obrigatórios nulos.
*   **Solução:**
    1.  Garanta que o Lombok esteja configurado corretamente no `pom.xml` (propriedade `lombok.version` e `maven-compiler-plugin` com `annotationProcessorPaths`).
    2.  Remova qualquer construtor padrão `public Tarefa() {}` adicionado manualmente, pois o `@NoArgsConstructor` do Lombok deve ser suficiente quando configurado corretamente.
    3.  Verifique se o Lombok está instalado e integrado à sua IDE (Eclipse) conforme as instruções acima.
    4.  Use `Invoke-RestMethod` no PowerShell para enviar o JSON, pois ele lida melhor com a formatação.

### 3. `java.lang.IllegalArgumentException: Name for argument of type [java.lang.Long] not specified` (Erro nos testes)

*   **Causa:** O compilador Java não está incluindo os nomes dos parâmetros dos métodos no bytecode, o que o Spring precisa para injetar valores em `@PathVariable` ou `@RequestParam`.
*   **Solução:** Adicione a flag `-parameters` ao `maven-compiler-plugin` no seu `pom.xml`:
    ```xml
    <plugin>
        <groupId>org.apache.maven.plugins</groupId>
        <artifactId>maven-compiler-plugin</artifactId>
        <version>3.8.1</version>
        <configuration>
            <annotationProcessorPaths>
                <path>
                    <groupId>org.projectlombok</groupId>
                    <artifactId>lombok</artifactId>
                    <version>${lombok.version}</version>
                </path>
            </annotationProcessorPaths>
            <compilerArgs>
                <arg>-parameters</arg>
            </compilerArgs>
        </configuration>
    </plugin>
    ```
    Após essa alteração, execute `mvn clean install` novamente.

## Contribuição

Este projeto foi desenvolvido como parte do projeto avaliativo da disciplina de Laboratório de Desenvolvimento Multiplataforma do 6º semestre de DSM da FATEC Franca.

## Autor

[Fabio Antimo Modesto Salvatore ]
[Gabriel Abramovick Bortoliero de Souza]

