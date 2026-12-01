```mermaid
    classDiagram
        Usuario "1" *-- "1"Agenda
        Contato "0..*" -- "1*"Agenda
        Telefone "0..*" -- "1" Contato
        Email "0..*" -- "1" Contato
        
        class Contato{
            - String nome
            - String sobrenome
            - LocalDate dataNasc
            - ArrayList~Telefone~ telefones
            - ArrayList~Email~ emails
        }
        
        class Agenda{
            - ArrayList~Contato~ contatos
            + listar
        }
        
        class Usuario {
            - Sring nome
        }
```