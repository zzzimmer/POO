# Sugestão: método `matricular`

O método fica em `Aluno`, porque Aluno ◆ Matricula é **composição**: o "todo" cria as próprias partes.
Quem chama é a `Main`, que tem em mãos o aluno e o curso.

## Classes

```mermaid
classDiagram
    class Main {
        +main(args: String[]) void
    }

    class Aluno {
        -nome: String
        -cpf: String
        -dataNasc: LocalDate
        -matriculas: ArrayList~Matricula~
        +matricular(matricula: String, curso: Curso) void
    }

    class Matricula {
        -matricula: String
        -situacao: String
        -dataMatricula: LocalDate
        -curso: Curso
    }

    class Curso {
        -idCurso: int
        -nome: String
    }

    Main ..> Aluno : chama matricular()
    Aluno "1" *-- "1..*" Matricula : cria e guarda
    Matricula "0..*" o-- "1" Curso : referencia
```

## Quem chama quem

```mermaid
sequenceDiagram
    participant M as Main
    participant A as aluno : Aluno
    participant Mt as Matricula

    M->>A: matricular("2026001", curso)
    A->>Mt: new Matricula("2026001", "Ativa", curso)
    Mt-->>A: nova matrícula
    A->>A: matriculas.add(novaMatricula)
```

- O `Curso` vem de fora: ele já existe por conta própria (agregação).
- A `Matricula` nasce **dentro** de `matricular`: ninguém de fora faz `new Matricula(...)` (composição).
- A situação inicial ("Ativa") pode ser definida pelo próprio método, em vez de vir como parâmetro.
