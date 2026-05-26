import java.util.ArrayList;

public class Artista {
    private String nome;
    private String nacionalidade;
    private ArrayList<Musica> musicas = new ArrayList<>();

    public Artista(String nome, String nacionalidade) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }

    public Artista(String nome, String nacionalidade, ArrayList<Musica> musicas) {
        this.nome = nome;
        this.nacionalidade = nacionalidade;
        this.musicas = musicas;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public ArrayList<Musica> getMusicas() {
        return musicas;
    }

    public void setMusicas(ArrayList<Musica> musicas) {
        this.musicas = musicas;
    }

    @Override
    public String toString() {
        return "Artista{" +
                "nome='" + nome + '\'' +
                ", nacionalidade='" + nacionalidade + '\'' +
                ", musicas=" + musicas +
                '}';
    }
}
