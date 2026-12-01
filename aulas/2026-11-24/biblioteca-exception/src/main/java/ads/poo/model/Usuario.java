package ads.poo.model;

import java.util.ArrayList;

public class Usuario {
    private long id;
    private String nome;
    private ArrayList<Emprestimo> emprestimos;


    public Usuario(long id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }
}
