# Associação entre classes

> "A modelagem de entidade e relacionamentos é o que define a estrutura dos dados e as interações entre eles. Essa modlagem indica quais as informações relevantes para o sistema e quais serão armazenadas e manipuladas"

---

## Entidade

**Entidade:** é um objeto que pode ser distignuido dentro do sistema.
A entidade tem um sentido de ser naquele sistema.

- Aluno "Juca"
- Livro "Padrões de projeto em UML"

## Relacionamento

**Relacionamento:** é a associação entre duas ou mais entidades.

- Juca **possui** matricula em Curso
- Utilizando UML e padrões de projeto **escrito por** Craig Larman

## Atributos

Atributos pertencem a uma **entidade ou relacionamento**

- Todo Aluno tem um **nome**
- Todo Livro tem **titulo, ISBN**
- O relacionamento "Aluno **possui** Matricula em Curso" tem o atributo **data de matrícula**
- O relacionamento "Livro **escrito por** Autor tem o atributo **ordem de autoria**"

---

## Do modelo para as classes

Conceitualmente:

| Modelo ER         | Orientação a objetos       |
|-------------------|----------------------------|
| **entidades**     | instâncias de **classes**  |
| **atributos**     | **variáveis de instância** |
| **relacionamentos** | **associações** entre classes |

---

## Exemplo: Livro e Editora

No exemplo citado, um Livro precisa armazenar informações relacionadas ao modelo deste objeto.
Dessa forma, o **nome da editora** é uma informação importante. Mas a **cidade** de uma editora, não concerne ao Livro.

A maneira adequada de amarrar esse sistema é criar uma associação entre classes.
Para o caso, se faz uma associação de agregação entre Livro e Editora.

- Editora pode ter nenhum ou vários livros.
- Livro sempre tem UMA editora.

Dessa forma, o atributo **editora** em Livro é o suficiente para essa relação.

> **Navegação inversa (Editora → Livro)**
>
> O caminho inverso Editora -> Livro é opcional e se faz necessário quando o domínio do projeto tem alguma regra de negócio, por exemplo: Exemplo: "uma editora não pode ter mais de N livros no mesmo ano". Aí Editora precisa enxergar seus livros para validar a regra.
>
> Ciclo de vida controlado pela editora. Se excluir a editora deve excluir os livros (cascade, orphanRemoval), o lado "um" precisa conhecer o lado "muitos". Mas isso já tende a ser composição, não agregação.
> 

### Continuação: Livro, Editora e Autor

Um livro pode ter varios autores e um autor pode ter escrito vários livros. Sem relação com editora.
Cabe uma classe para autor devido o conjunto de suas infos.

Autor "1..M" --o "0..M" Livro 

Caracteriza uma agregação. Da mesma forma Livro enxerga uma Editora, Livro enxerga 1 ou * autores. 
