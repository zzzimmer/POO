```mermaid
classDiagram
    Pessoa <|-- Aluno
    Pessoa <|-- Funcionario
    Funcionario <|-- Professor
    Funcionario <|-- Coordenador
    Funcionario <|-- Diretor

    class Pessoa {
    }
    
    class Aluno {
    }
```
