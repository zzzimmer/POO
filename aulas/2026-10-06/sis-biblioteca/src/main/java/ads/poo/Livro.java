package ads.poo;

import java.util.ArrayList;
import java.util.List;

public class Livro {
    private static int contador = 0;
    private final int idLivro;
    private String titulo;
    private String idioma;
    private ArrayList<Autor> autores;
    private ArrayList<Edicao> edicao = new ArrayList<>();

    public Livro (String titulo,
                  String idioma,
                  ArrayList<Autor>autores){
        this.idLivro = contador++;
        this.titulo = titulo;
        this.idioma = idioma;
        this.autores = autores;
    }

    public void adicionarEdicao (int ano,
                                  int paginas,
                                  String isbn,
                                  Editora editora){
        edicao.add(new Edicao(ano, paginas, isbn, editora));
    }

    public int getIdLivro() {
        return idLivro;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public ArrayList<Autor> getAutores() {
        return autores;
    }

    public void setAutores(ArrayList<Autor> autores) {
        this.autores = autores;
    }

    public ArrayList<Edicao> getEdicao() {
        return edicao;
    }

    public void setEdicao(ArrayList<Edicao> edicao) {
        this.edicao = edicao;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "idLivro=" + idLivro +
                ", titulo='" + titulo + '\'' +
                ", idioma='" + idioma + '\'' +
                ", autores=" + autores +
                ", edicao=" + edicao +
                '}';
    }
}
