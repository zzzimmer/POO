import java.time.LocalDate;
import java.util.ArrayList;

public class Aluno {
    private String nome;
    private String cpf;
    private LocalDate dataNasc;

    private ArrayList<Matricula> matriculas;

    public Aluno (String nome, String cpf, LocalDate dataNasc){
        this.nome = nome;
        this.cpf = cpf;
        this.dataNasc = dataNasc;
    }
}
