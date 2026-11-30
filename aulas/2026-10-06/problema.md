 Por que no exemplo do sistema da biblioteca não foi usado classe associativa se é o mesmo cenário do 
sistema academico de exempo? Olhando o diagrama, eles tem a mesma cardinalidade [Image #9] [Image #10] 
[Image #11]
[Image #9]
[Image #10]
[Image #11]

Boa observação. Na implementação, os dois diagramas são idênticos:

- Livro ◆— Edicao ◇— Editora
- Aluno ◆— Matricula ◇— Curso

Mesmos losangos, mesmas cardinalidades, mesma posição dos atributos. Isso não é coincidência: toda 
classe associativa, quando vira código, se transforma exatamente nesse padrão, uma classe no meio que 
guarda uma referência para uma ponta e é guardada pela outra. O slide 8 do sistema acadêmico é a 
implementação do slide 9.

A diferença está no modelo conceitual, ou seja, em como você enxerga o domínio antes de pensar em 
código:

- Matrícula não é uma "coisa" do mundo real. Ela é o vínculo entre um aluno e um curso. Os atributos 
dela (situação, data) só existem porque aquele aluno se ligou àquele curso. A primeira coisa que você 
enxerga é a relação muitos-para-muitos entre Aluno e Curso, e depois percebe que essa relação tem 
dados próprios. Esse é o caso clássico de classe associativa.
- Edição é uma coisa concreta: um volume com páginas, um ISBN, algo que você segura na mão. Você a 
enxerga primeiro como "uma versão do livro", e a editora é só uma característica dela. Ninguém pensa 
em "a relação entre Livro e Editora, que tem número de páginas".

Some a isso o ponto que falamos antes: a classe associativa supõe uma ocorrência por par. Um aluno 
costuma ter uma matrícula por curso, mas a mesma editora lança várias edições do mesmo livro.

Então o professor poderia ter desenhado a biblioteca com classe associativa, e o código seria o mesmo. 
Ele escolheu cada forma pelo que fica mais natural de explicar em cada domínio.
