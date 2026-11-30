import java.time.LocalDate;

public class Matricula {
    private String matricula;
    private String situacao;
    private LocalDate dataMatricula;

    private Curso curso;

    public Matricula (String matricula, String situacao, Curso curso){
        this.matricula = matricula;
        this.situacao = situacao;
        this.curso = curso;
        this.dataMatricula = LocalDate.now();
    }

}
