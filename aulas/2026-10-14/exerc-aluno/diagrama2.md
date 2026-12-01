# Diagrama 2: cargos como associação

A herança fica só para o que a pessoa **é** e não muda (Aluno, Funcionario, Professor).
Coordenador e Diretor viram **cargos** que um funcionário **ocupa** por um período.

```mermaid
classDiagram
    Pessoa <|-- Aluno
    Pessoa <|-- Funcionario
    Funcionario <|-- Professor

    Funcionario "1" *-- "0..*" Ocupacao : historico
    Ocupacao "0..*" o-- "1" Cargo

    class Pessoa {
        <<abstract>>
        -nome: String
        -cpf: String
        -dataNasc: LocalDate
    }

    class Aluno {
        -matricula: String
    }

    class Funcionario {
        -salario: double
        -ocupacoes: ArrayList~Ocupacao~
        +assumirCargo(cargo: Cargo) void
        +deixarCargo() void
        +getCargoAtual() Cargo
        +calcularSalario() double
    }

    class Professor {
        -areaAtuacao: String
    }

    class Ocupacao {
        -dataInicio: LocalDate
        -dataFim: LocalDate
        -cargo: Cargo
        +isAtiva() boolean
    }

    class Cargo {
        -nome: String
        -gratificacao: double
    }
```

## Como ler

- **Cargo**: "Coordenador" e "Diretor" passam a ser **objetos** de `Cargo`, e não classes. Um cargo novo (ex.: "Secretário") não exige classe nova.
- **Ocupacao**: o vínculo entre um funcionário e um cargo, com período (`dataInicio`, `dataFim`). É o mesmo papel da `Matricula` entre Aluno e Curso.
  - `dataFim == null` significa que o cargo está ativo.
- **Funcionario ◆ Ocupacao** (composição): o histórico pertence ao funcionário, e `assumirCargo` cria a ocupação por dentro, como `Aluno.matricular`.
- **Ocupacao ◇ Cargo** (agregação): o cargo existe por conta própria e é compartilhado por várias ocupações ao longo do tempo.

## O que isso resolve

- **Troca de função**: o coordenador que vira diretor continua sendo o **mesmo objeto**. Encerra uma ocupação e abre outra, e o histórico fica guardado.
- **Quem pode ocupar cargos**: qualquer `Funcionario`, seja professor ou não. Se no domínio só não-professores puderem, isso vira uma regra dentro de `assumirCargo`, e não uma restrição da hierarquia.
- **Comportamento diferente por cargo**: `calcularSalario()` soma `salario` + `gratificacao` do cargo atual, sem precisar de uma subclasse por cargo.
