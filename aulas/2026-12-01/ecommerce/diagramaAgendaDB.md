Proposta: diagrama de classes que modele as interações da agenda com as formas de persistência.

```mermaid
classDiagram
    
    Agenda o-- DAO
    
    DAO <|-- Memoria
    DAO <|-- Arquivo
    DAO <|-- BancoDados
    
    class Agenda{
        - ArrayList~Contato~ contatos
    }
    
    class DAO{
        <<interface>>
        +create()
        +read()
        +update()
        +delete()
    } 
    
    class Memoria{
    }
    class Arquivo{ 
        - String nomeArquivo   
    }
    class BancoDados{
        - String endereco
    }
    
```