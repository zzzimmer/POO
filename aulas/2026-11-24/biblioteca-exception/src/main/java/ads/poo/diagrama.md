```mermaid
classDiagram
    Usuario "1" -- "*" Emprestimo
    Livro "1" -- "*" Emprestimo
    Biblioteca "1" o-- "0..*" Usuario
    Biblioteca "1" o-- "0..*" Livro
    
    class Biblioteca{ 
        - ArrayList~Usuario~ usuarios
        - ArrayList~Livro~ livros
        + emprestaLivro(Usuario u, Livro l)
        + recebeLivro(Usuario u, Livro l)
    }

    class Usuario{
        - long id
        - String nome
        - ArrayList~Emprestimo~ emprestimos
    }

    class Livro{
        - long id
        - String descricao
        - String isbn
    }
    
    class Emprestimo{
        - Usuario usuario
        - Livro livro
        - boolean ativo
        - boolean regular
        - LocalDate dataInicio
        - LocalDate dataFim
    }
```
