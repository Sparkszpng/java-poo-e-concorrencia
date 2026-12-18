# Java — POO e Programação Concorrente

Coleção de projetos práticos desenvolvidos em **Java** aplicando pilares da Programação Orientada a Objetos (abstração, herança, polimorfismo e encapsulamento), tratamento de exceções e programação concorrente com `Thread` e `Runnable`.

## Estrutura do Repositório

```text
java-poo-e-concorrencia/
├── sistema-gestao-academica/        # Modelagem acadêmica com herança, composição e polimorfismo
├── calculadora-geometrica/          # CLI interativa com polimorfismo e validação de entradas
└── executor-tarefas-concorrentes/   # Execução paralela de tarefas com Threads e sincronização
```

---

## Projetos

### 1. Sistema de Gestão Acadêmica (`sistema-gestao-academica/`)
Simulação de um sistema acadêmico modelando pessoas, turmas e disciplinas.

- **Conceitos aplicados:** Classe abstrata (`Pessoa`), herança (`Aluno`, `Professor`), sobrescrita de métodos (`apresentar()`), encapsulamento com coleções imutáveis e composição (`Turma`, `Disciplina`).
- **Como executar:**
  ```bash
  javac -d out sistema-gestao-academica/src/*.java
  java -cp out Main
  ```

### 2. Calculadora de Figuras Geométricas (`calculadora-geometrica/`)
Aplicação de linha de comando com menu interativo para cálculo de áreas de figuras planas.

- **Conceitos aplicados:** Polimorfismo via classe abstrata (`FiguraGeometrica` → `Quadrado`, `Circulo`, `Triangulo`), validação de invariantes nos construtores e tratamento de exceções (`InputMismatchException`).
- **Como executar:**
  ```bash
  javac -d out calculadora-geometrica/src/*.java
  java -cp out Main
  ```

### 3. Executor de Tarefas Concorrentes (`executor-tarefas-concorrentes/`)
Simulação de execução concorrente de downloads utilizando abstração sobre `Thread` e `Runnable`.

- **Conceitos aplicados:** Concorrência (`start()`, `join()`, `interrupt()`), separação entre tarefa (`TarefaDownload`) e executor (`ExecutorDeTarefa`), e preservação correta do estado de interrupção (`Thread.currentThread().interrupt()`).
- **Como executar:**
  ```bash
  javac -d out executor-tarefas-concorrentes/src/*.java
  java -cp out Main
  ```

---

## Requisitos

- **JDK 11+** (compatível com versões superiores)
