# 🚀 Task Manager - Java Clean Architecture

> Um projeto de gerenciamento de tarefas desenvolvido em **Java 21** seguindo os princípios da **Clean Architecture** e **Domain-Driven Design**.

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://openjdk.java.net/projects/jdk/21/)
[![Maven](https://img.shields.io/badge/Maven-3.8+-blue.svg)](https://maven.apache.org/)
[![Architecture](https://img.shields.io/badge/Architecture-Hexagonal-green.svg)](https://alistair.cockburn.us/hexagonal-architecture/)
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 📋 Sobre o Projeto

Este projeto foi desenvolvido como um **exemplo prático** de como estruturar uma aplicação Java moderna sem frameworks pesados (Spring, Quarkus), utilizando apenas **Java puro** e **Maven**. O foco principal é demonstrar a implementação de uma **arquitetura limpa e sustentável**.

### 🎯 Objetivos de Aprendizado

- ✅ **Arquitetura Hexagonal** (Ports and Adapters)
- ✅ **Domain-Driven Design** (DDD)
- ✅ **Clean Architecture** com separação clara de responsabilidades
- ✅ **Java 21** features (Records, Switch Expressions, Text Blocks)
- ✅ **Maven Multi-modules** para organização de código
- ✅ **Testes Unitários** com JUnit 5 e Mockito
- ✅ **Dependency Injection** manual e limpa

## 🏗️ Arquitetura do Projeto

```
┌─────────────────────────────────────────────────────┐
│                   🖥️ LAUNCHER                       │
│              (Console Application)                 │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────┴───────────────────────────────┐
│                    📡 API LAYER                     │
│                (Controllers)                       │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────┴───────────────────────────────┐
│                🎯 APPLICATION LAYER                 │
│              (Use Cases / Services)                │
│  ┌─────────────────────────────────────────────┐   │
│  │             💎 DOMAIN LAYER                 │   │
│  │        (Entities / Value Objects)           │   │
│  └─────────────────────────────────────────────┘   │
└─────────────────────┬───────────────────────────────┘
                      │
┌─────────────────────┴───────────────────────────────┐
│               🔧 INFRASTRUCTURE LAYER               │
│            (Repositories / External APIs)          │
└─────────────────────────────────────────────────────┘
```

## 📁 Estrutura do Projeto

```
task-manager/
├── 📄 pom.xml                          # Maven parent POM
├── 💎 domain/                          # Domain Layer
│   ├── 📦 entity/                      # Business Entities
│   ├── 🎯 valueobject/                 # Value Objects (TaskId, TaskStatus)
│   └── ⚠️ exception/                   # Domain Exceptions
├── 🎯 application/                     # Application Layer
│   ├── 🔌 port/input/                  # Input Ports (Use Cases)
│   ├── 🔌 port/output/                 # Output Ports (Repository Interfaces)
│   ├── ⚙️ usecase/                     # Use Case Implementations
│   └── 📤 dto/                         # Data Transfer Objects
├── 🔧 infrastructure/                  # Infrastructure Layer
│   └── 🗃️ repository/                  # Repository Implementations
├── 📡 api/                            # API Layer
│   └── 🎮 controller/                  # Controllers
└── 🚀 launcher/                       # Launcher Module
    ├── ⚙️ config/                      # Dependency Injection
    ├── 🖥️ console/                     # Console Interface
    └── 🎯 Main.java                    # Application Entry Point
```

## 🚀 Como Executar

### Pré-requisitos

- ☕ **Java 21+** ([Download](https://openjdk.java.net/projects/jdk/21/))
- 📦 **Maven 3.8+** ([Download](https://maven.apache.org/download.cgi))

### Passos de Execução

```bash
# 1. Clonar o repositório
git clone <repository-url>
cd task-manager

# 2. Compilar o projeto
mvn clean compile

# 3. Executar os testes
mvn test

# 4. Gerar o JAR executável
mvn clean package

# 5. Executar a aplicação
java -jar launcher/target/task-manager-launcher-1.0.0.jar
```

### 🎮 Interface da Aplicação

Quando executar, você verá este menu interativo:

```
🚀 Task Manager Started!
============================

📋 TASK MANAGER
1. Create Task
2. List All Tasks
3. Get Task by ID
4. Complete Task
5. Delete Task
0. Exit

Choose an option: 
```

## 📋 Funcionalidades

### ✅ Implementadas

- [x] **Criar tarefas** com título e descrição
- [x] **Listar todas as tarefas**
- [x] **Buscar tarefa por ID**
- [x] **Completar tarefas**
- [x] **Deletar tarefas**
- [x] **Validações de domínio** (título obrigatório, etc.)
- [x] **Tratamento de erros** robusto
- [x] **Testes unitários** abrangentes

### 🚧 Próximas Features

- [ ] **Persistência em banco** (H2/PostgreSQL)
- [ ] **API REST** HTTP
- [ ] **Logs estruturados**
- [ ] **Métricas de performance**
- [ ] **Docker support**
- [ ] **Filtros e busca avançada**

## 🧪 Testes

### Executar Todos os Testes

```bash
mvn test
```

### Executar Testes por Módulo

```bash
# Testes do Domain
mvn test -pl domain

# Testes da Application  
mvn test -pl application

# Testes da Infrastructure
mvn test -pl infrastructure
```

### Coverage Report

```bash
mvn jacoco:report
# Abrir: target/site/jacoco/index.html
```

## 🛠️ Tecnologias Utilizadas

### Core
- ☕ **Java 21** - Linguagem principal
- 📦 **Maven** - Gerenciamento de dependências e build
- 🏗️ **Multi-module Maven** - Organização modular

### Bibliotecas
- 🧪 **JUnit 5** - Testes unitários
- 🎭 **Mockito** - Mock objects para testes
- 📄 **Jackson** - Serialização JSON

### Padrões e Arquitetura
- 🔷 **Hexagonal Architecture** - Ports and Adapters
- 🎯 **Domain-Driven Design** - Modelagem do domínio
- 🏛️ **Clean Architecture** - Separação de responsabilidades
- 💉 **Dependency Injection** - Inversão de controle manual

## 📚 Conceitos Demonstrados

### 🎯 Domain-Driven Design
```java
// Value Object
public final class TaskId {
    private final String value;
    public static TaskId generate() { return new TaskId(UUID.randomUUID().toString()); }
}

// Entity
public class Task {
    private final TaskId id;
    private String title;
    private TaskStatus status;
    
    public void complete() {
        if (status == TaskStatus.COMPLETED) {
            throw new DomainException("Task is already completed");
        }
        this.status = TaskStatus.COMPLETED;
    }
}
```

### 🔌 Ports and Adapters
```java
// Input Port (Use Case Interface)
public interface TaskUseCase {
    TaskResponse createTask(TaskRequest request);
    List<TaskResponse> getAllTasks();
}

// Output Port (Repository Interface)  
public interface TaskRepository {
    Task save(Task task);
    List<Task> findAll();
}
```

### 🏗️ Java 21 Features
```java
// Records para DTOs
public record TaskRequest(String title, String description) {
    public TaskRequest {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty");
        }
    }
}

// Switch Expressions
public String getStatusDescription(TaskStatus status) {
    return switch (status) {
        case PENDING -> "Aguardando execução";
        case IN_PROGRESS -> "Em andamento";
        case COMPLETED -> "Finalizada";
        case CANCELLED -> "Cancelada";
    };
}
```

## 🎓 Lições Aprendidas

### ✅ **Arquitetura Limpa**
- Separação clara entre layers
- Regras de negócio isoladas no domínio
- Fácil teste e manutenção

### 🔌 **Ports and Adapters**
- Baixo acoplamento entre camadas
- Fácil substituição de implementações
- Testabilidade excelente

### 💎 **Domain-Driven Design**
- Modelagem rica do domínio
- Value Objects imutáveis
- Validações no local correto

### 🧪 **Test-Driven Development**
- Cobertura de testes alta
- Refactoring seguro
- Documentação viva através dos testes

## 🤝 Contribuições

Este projeto foi desenvolvido com o objetivo de **aprendizado e demonstração**. Contribuições são bem-vindas!

### Como Contribuir

1. 🍴 **Fork** o projeto
2. 🌟 **Criar feature branch** (`git checkout -b feature/nova-funcionalidade`)
3. 💾 **Commit** suas mudanças (`git commit -m 'Adiciona nova funcionalidade'`)
4. 📤 **Push** para a branch (`git push origin feature/nova-funcionalidade`)
5. 🔄 **Abrir Pull Request**

## 📄 Licença

Este projeto está licenciado sob a [MIT License](LICENSE).

## 🤖 Desenvolvimento Assistido por IA

Este projeto foi desenvolvido com a assistência da **Inteligência Artificial Claude (Anthropic)**, demonstrando como a IA pode ser uma ferramenta valiosa no processo de aprendizado e desenvolvimento de software.

### 🧠 Como a IA Ajudou

- 📚 **Ensino de conceitos** de Clean Architecture e DDD
- 🏗️ **Estruturação do projeto** Maven multi-módulos
- 🔧 **Resolução de problemas** técnicos e de configuração
- 📝 **Geração de código** seguindo boas práticas
- 🧪 **Criação de testes** unitários abrangentes
- 📖 **Documentação** detalhada e didática

### 💡 Benefícios da Parceria Humano-IA

- ⚡ **Aceleração do aprendizado** de conceitos complexos
- 🎯 **Foco na arquitetura** em vez de detalhes de configuração
- 🔍 **Análise crítica** de decisões de design
- 📚 **Explicações detalhadas** de cada conceito aplicado
- 🚀 **Prototipagem rápida** de ideias

> **Nota**: A IA foi uma ferramenta de assistência, mas todas as decisões arquiteturais, validações e compreensão dos conceitos foram direcionadas pelo desenvolvedor humano.

## 👤 Autor

Desenvolvido por **Alexander** com assistência da IA Claude.

---

⭐ **Se este projeto foi útil para você, considere dar uma estrela!**

📬 **Dúvidas ou sugestões?** Abra uma [issue](../../issues) ou entre em contato!