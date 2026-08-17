# Gerenciador de Tarefas

Aplicação desenvolvida em Java para gerenciamento de tarefas através de operações CRUD (Criar, Ler, Atualizar e Excluir), utilizando uma arquitetura organizada em camadas e conceitos de Orientação a Objetos.

## Status

✅ Projeto concluído

## Objetivo

Permitir o controle de tarefas através de um menu interativo, oferecendo funcionalidades de cadastro, consulta, atualização, conclusão e exclusão de tarefas.

## Tecnologias Utilizadas

- Java
- Orientação a Objetos
- Collections Framework
- Streams API
- Enums
- Exceptions
- Console Application

## Funcionalidades

### Gerenciamento de Tarefas

- Criar tarefas
- Editar tarefas
- Excluir tarefas
- Marcar tarefas como concluídas
- Listar todas as tarefas
- Listar apenas tarefas pendentes

### Controle de Informações

- Identificador único automático
- Prioridade da tarefa
- Status da tarefa
- Data de criação
- Data de conclusão

### Validações

- Descrição obrigatória
- Tratamento de IDs inexistentes
- Tratamento de dados inválidos
- Controle de regras de negócio

## Estrutura do Projeto

```text
src/
├── model/
│   ├── Prioridade.java
│   ├── StatusTarefa.java
│   └── Tarefa.java
│
├── exception/
│   ├── TarefaNaoEncontradaException.java
│   └── DescricaoInvalidaException.java
│
├── repository/
│   └── TarefaRepository.java
│
├── service/
│   └── TarefaService.java
│
├── util/
│   └── InputReader.java
│
└── Main.java
```

## Conceitos Aplicados

- Encapsulamento
- Orientação a Objetos
- Repository Pattern
- Service Layer
- Collections
- Streams API
- Tratamento de Exceções
- Separação de Responsabilidades
- Organização em Camadas

## Como Executar

1. Compile os arquivos Java:

```bash
javac src/**/*.java
```

2. Execute a aplicação:

```bash
java Main
```

## Fluxo da Aplicação

1. O sistema exibe o menu principal.
2. O usuário escolhe uma operação.
3. Os dados necessários são solicitados.
4. O serviço valida as informações.
5. O repositório executa a operação.
6. O resultado é exibido ao usuário.
7. O processo se repete até o encerramento da aplicação.

## Aprendizados

Este projeto permitiu praticar:

- Implementação de operações CRUD
- Organização em camadas
- Utilização de Collections
- Manipulação de Streams API
- Criação de exceções customizadas
- Modelagem de entidades
- Aplicação de regras de negócio
- Separação entre camada de serviço e persistência

## Melhorias Futuras

- Persistência em banco de dados
- Interface gráfica
- Filtros avançados
- Ordenação personalizada
- Exportação de tarefas
- Controle de usuários

## Autor

Danilo Barbosa