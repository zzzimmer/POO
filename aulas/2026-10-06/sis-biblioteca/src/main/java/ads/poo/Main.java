package ads.poo;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    Autor autor = new Autor("Fulano");
    Editora editora = new Editora("Das letras", "Biguaçu");
    ArrayList<Autor> autores = new ArrayList<>();
    autores.add(autor);
    Livro livro = new Livro("Solitaria","PT", autores);


    livro.adicionarEdicao(2001, 210, "ROOSew3", editora);

    System.out.println(livro);

    }
}