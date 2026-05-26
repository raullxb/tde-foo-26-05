public class Musica {
    private String nomeMusica;
    private String estilo;
    private Integer duracaoSegundos;

    public Musica() {
    }

    public Musica(String nomeMusica, String estilo, Integer duracaoSegundos) {
        this.nomeMusica = nomeMusica;
        this.estilo = estilo;
        this.duracaoSegundos = duracaoSegundos;
    }

    public String getNomeMusica() {
        return nomeMusica;
    }

    public void setNomeMusica(String nomeMusica) {
        this.nomeMusica = nomeMusica;
    }

    public String getEstilo() {
        return estilo;
    }

    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }

    public Integer getDuracaoSegundos() {
        return duracaoSegundos;
    }

    public void setDuracaoSegundos(Integer duracaoSegundos) {
        this.duracaoSegundos = duracaoSegundos;
    }

    @Override
    public String toString() {
        return "Musica{" +
                "nomeMusica='" + nomeMusica + '\'' +
                ", estilo='" + estilo + '\'' +
                ", duracaoSegundos=" + duracaoSegundos +
                '}';
    }
}
