# Java — Programação Orientada a Objetos e Concorrência

## 1. Descrição

Repositório com três projetos independentes em Java SE demonstrando na prática Programação Orientada a Objetos (classes abstratas, herança, polimorfismo, encapsulamento e composição), tratamento de exceções com validação de entradas e execução concorrente com `Thread` e `Runnable`.

## 2. Contexto e Objetivo

Consolidado a partir de atividades de Programação Orientada a Objetos da graduação em Sistemas de Informação, o repositório organiza em módulos distintos os fundamentos essenciais de modelagem de domínio e concorrência nativa na JVM.

## 3. Funcionalidades Existentes

- **Sistema de Gestão Acadêmica (`sistema-gestao-academica/`):** modelagem de `Pessoa` (abstrata), `Aluno`, `Professor`, `Turma` e `Disciplina`, com apresentação polimórfica (`apresentar()`), validação de argumentos nulos (`Objects.requireNonNull`) e exposição imutável de listas (`Collections.unmodifiableList`).
- **Calculadora de Figuras Geométricas (`calculadora-geometrica/`):** menu interativo em linha de comando utilizando polimorfismo via `FiguraGeometrica` (`Quadrado`, `Circulo`, `Triangulo`), validação de invariantes nos construtores (`IllegalArgumentException`) e tratamento de `InputMismatchException`.
- **Executor de Tarefas Concorrentes (`executor-tarefas-concorrentes/`):** simulação paralela de três tarefas de download (`TarefaDownload implements Runnable`) gerenciadas por `ExecutorDeTarefa` (`start()`, `join()`, `interrupt()`, `isAlive()`), com preservação correta do estado de interrupção (`Thread.currentThread().interrupt()`).

## 4. Tecnologias Utilizadas

- Java SE (validado com **Eclipse Temurin OpenJDK 21.0.13.1+2-LTS**, compatível com JDK 11+)
- Bibliotecas padrão da JVM (`java.util`, `java.lang.Thread`, `java.lang.Runnable`)

## 5. Estrutura do Projeto

```text
java-poo-e-concorrencia/
├── sistema-gestao-academica/
│   └── src/
│       ├── Pessoa.java
│       ├── Aluno.java
│       ├── Professor.java
│       ├── Turma.java
│       ├── Disciplina.java
│       └── Main.java
├── calculadora-geometrica/
│   └── src/
│       ├── FiguraGeometrica.java
│       ├── Circulo.java
│       ├── Quadrado.java
│       ├── Triangulo.java
│       └── Main.java
├── executor-tarefas-concorrentes/
│   └── src/
│       ├── ExecutorDeTarefa.java
│       ├── TarefaDownload.java
│       └── Main.java
├── .gitignore
└── README.md
```

## 6. Instruções de Instalação

Requer um **JDK 11 ou superior** instalado com `javac` e `java` disponíveis no `PATH` (testado no Temurin JDK 21 LTS).

```bash
git clone https://github.com/Sparkszpng/java-poo-e-concorrencia.git
cd java-poo-e-concorrencia
```

## 7. Instruções de Execução

Compile cada módulo em um diretório de saída próprio (pois todos definem a classe de entrada `Main` no pacote padrão):

```bash
# 1. Sistema de Gestão Acadêmica
javac -Xlint:all -encoding UTF-8 -d out/academico sistema-gestao-academica/src/*.java
java -cp out/academico Main

# 2. Calculadora de Figuras Geométricas
javac -Xlint:all -encoding UTF-8 -d out/calculadora calculadora-geometrica/src/*.java
java -cp out/calculadora Main

# 3. Executor de Tarefas Concorrentes
javac -Xlint:all -encoding UTF-8 -d out/concorrente executor-tarefas-concorrentes/src/*.java
java -cp out/concorrente Main
```

> No Windows com JDK 21, se a saída redirecionada exibir acentos incorretos, adicione `-Dstdout.encoding=UTF-8` ao comando `java`.

## 8. Demonstrações Reais

Foram gerados diagramas de classes UML estritamente compatíveis com as classes implementadas nos três módulos e capturas reais de compilação e saída no terminal com JDK 21 LTS (disponíveis no pacote de entrega da V4.1 do portfólio).

## 9. Testes Executados

Testes realizados com **Eclipse Temurin JDK 21.0.13.1-LTS**:
- **Compilação:** `3/3` módulos compilados com `javac -Xlint:all -encoding UTF-8` com `ExitCode = 0` e **zero warnings**.
- **Sistema de Gestão Acadêmica:** executou (`ExitCode = 0`), imprimindo a chamada polimórfica de `apresentar()` sobre `List<Pessoa>` (2 professores e 2 alunos fictícios), lista da turma `ADS-2026-1` e resumo das disciplinas `BD-068` e `POO-075`.
- **Calculadora Geométrica:** testada com entrada textual inválida (`abc` capturada via `InputMismatchException`), opção fora do intervalo (`9`), lado negativo (`-3` rejeitado antes de aceitar `5 -> 25,00`), círculo de raio `3 -> 28,27`, triângulo de base `6` e altura `4 -> 12,00` e encerramento limpo (`ExitCode = 0`).
- **Executor de Tarefas Concorrentes:** executou (`ExitCode = 0`), iniciando `worker-1`, `worker-3` e `worker-2` em paralelo e concluindo na ordem das durações configuradas (`dados.csv` 800 ms -> `relatorio.pdf` 1200 ms -> `backup.zip` 1500 ms) antes de liberar a thread principal após os `join()`.

## 10. Aprendizados Técnicos Documentados

- Aplicação concreta de abstração, herança e polimorfismo sem sobre-engenharia.
- Proteção de invariantes em construtores e encapsulamento de listas internas com `Collections.unmodifiableList`.
- Recuperação de `InputMismatchException` no `Scanner` sem loops infinitos e gerenciamento seguro de recursos com `try-with-resources`.
- Separação entre unidade de trabalho (`Runnable`) e controle de ciclo de vida da `Thread`, restaurando o estado de interrupção no tratamento de `InterruptedException`.

## 11. Limitações

- Os módulos utilizam pacote padrão (*default package*) e não possuem gerenciador de build (Maven/Gradle) nem suíte de testes automatizados (JUnit).
- O módulo concorrente cria threads diretamente (`new Thread(...)`) com `Thread.sleep` simulado; não utiliza `ExecutorService` nem I/O de rede real.
- O `Scanner.nextDouble()` na calculadora segue o separador decimal do locale do sistema operacional (vírgula em `pt-BR`, ponto em `en-US`).

## 12. Referência ao Portfólio Profissional

- Portfólio de Samuel de Melo Chaves: https://portfolio-samuel-de-melo-chaves.figma.site/
- Perfil GitHub: https://github.com/Sparkszpng
