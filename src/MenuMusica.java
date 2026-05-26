public class MenuMusica {
    public void inicio(Artista artista) {
        int opcao;
        do {
            IO.println("Menu musicas");
            IO.println("1 - Adicionar música: ");
            IO.println("2 - Editar música: ");
            IO.println("3 - Remover música: ");
            IO.println("4 - Listar música: ");
            IO.println("0 - Sair Menu Musica");

            opcao = Integer.parseInt(IO.readln("Digite uma opção: "));

            switch (opcao) {
                case 1:
                    adicionar(artista);
                    break;
                case 2:
                    editar(artista);
                    break;
                case 3:
                    remover(artista);
                    break;
                case 4:
                    listar(artista);
                    break;
                case 0:
                    IO.println("Saindoo");
                    break;
                default:
                    break;
            }
        } while (opcao != 0);
    }

    public void adicionar(Artista artista) {
        String nomeMusica = IO.readln("Digite nome da musica: ");
        String estilo = IO.readln("Digite o estilo: ");
        String duracaoSegundos1 = IO.readln("Digite quantos segundos: ");
        Integer duracaoSegundos = Integer.parseInt(duracaoSegundos1);
        Musica musica = new Musica(nomeMusica, estilo, duracaoSegundos);
        artista.getMusicas().add(musica);
    }

    public void listar(Artista artista) {
        for (int i = 0; i < artista.getMusicas().size(); i++) {
            IO.println("Lista de músicas: " + i);

            IO.println(artista.getNome().toString());

            IO.println(artista.getMusicas().get(i).toString());

        }
    }

    public void editar(Artista artista) {
        listar(artista);
        int indice = Integer.parseInt(IO.readln("Digite indice: "));
        artista.getMusicas().get(indice).setNomeMusica(IO.readln("Digite nome novo musica: "));
        artista.getMusicas().get(indice).setEstilo(IO.readln("Digite novo estilo: "));
        artista.getMusicas().get(indice).setDuracaoSegundos(Integer.parseInt(IO.readln("Nova diração segundos: ")));
    }

    public void remover(Artista artista) {
        listar(artista);
        int indice = Integer.parseInt(IO.readln("Digite numero para remover: "));
        artista.getMusicas().remove(indice);
    }
}

