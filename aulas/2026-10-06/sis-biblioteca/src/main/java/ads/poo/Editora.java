package ads.poo;

public class Editora {
    private static int contador = 0;
    private final int idEditora;
    private String nome;
    private String cidade;

    public int getIdEditora() {
        return idEditora;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public Editora(String nome, String cidade) {
        this.idEditora = contador++;
        this.nome = nome;
        this.cidade = cidade;
    }
}
