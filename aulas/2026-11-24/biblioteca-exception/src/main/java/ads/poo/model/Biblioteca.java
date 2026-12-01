package ads.poo.model;

import ads.poo.exception.BibliotecaException;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private ArrayList<Usuario> usuarios;
    private ArrayList<Livro> livros;

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }


    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public void emprestaLivro(Usuario u, Livro l) throws BibliotecaException {
        if (l.isEmprestado()){
            throw new BibliotecaException("Livro indisponível");
        }else if (u.getEmprestimos().size()<=3) {
            throw new BibliotecaException("Usuário contem mais três emprestimos");
        } else {
            Emprestimo emprestimo = new Emprestimo();
            emprestimo.setLivro(l);
            emprestimo.setUsuario(u);
            u.getEmprestimos().add(emprestimo);
            l.setEmprestado(true);
        }
    }

}
