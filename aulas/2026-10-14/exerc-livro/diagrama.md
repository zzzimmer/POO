```mermaid
    classDiagram
        Exemplar <|-- Periodico
        Exemplar <|-- Livro
        Periodico <|-- Jornal
        Periodico <|-- Revista
        Periodico <|-- Gibi
        
        class Periodico{
            - String ISSN
        }
        
        class Livro{
            - String ISBN
        }
```