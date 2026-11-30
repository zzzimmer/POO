public class Curso {

    private static int contador = 0;
    private final int idCurso;
    private String nome;

    public Curso (String nome){
        this.idCurso = contador++;
        this.nome = nome;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
