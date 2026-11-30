package ads.poo;

public class Autor {
    private static int contador = 0;
    private final int idAutor;
    private String nome;

    public static int getContador() {
        return contador;
    }

    public static void setContador(int contador) {
        Autor.contador = contador;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Autor(String nome) {
        this.idAutor = contador++;
        this.nome = nome;
    }
}
