import java.util.ArrayList;

public class MenuArtista {
    private ArrayList<Artista> artistas = new ArrayList<>();
    private MenuMusica menuMusica = new MenuMusica();

    public void incio() {
        int opcao;
        do {
            IO.println("Menu Artista: ");
            IO.println("1 - Adicionar");
            IO.println("2 - Editar");
            IO.println("3 - Remover");
            IO.println("4 - Listar");
            IO.println("0 - Sair");

            opcao = Integer.parseInt(IO.readln("Digite uma opção: "));

            switch (opcao) {
                case 1:
                    adicionar();
                    break;
                case 2:
                    editar();
                    break;
                case 3:
                    remover();
                    break;
                case 4:
                    listar();
                    break;
                case 0:
                    break;
                default:
                    break;
            }
        } while (opcao != 0);
    }

    public void adicionar() {
        String nome = IO.readln("Digite o nome do artista: ");
        String nacionalidade = IO.readln("Digite a nacionalidade: ");
        Artista artista = new Artista(nome, nacionalidade);
        artistas.add(artista);
        MenuMusica menuMusica = new MenuMusica();
        menuMusica.inicio(artista);
    }

    public void listar() {
        for (int i = 0; i < artistas.size(); i++) {
            IO.println("Lista completa" + i);
            IO.println(artistas.get(i).toString());
        }
    }

    public void editar() {
        listar();
        int indice = Integer.parseInt(IO.readln("Digite indice para editar: "));
        artistas.get(indice).setNome(IO.readln("Digite novo nome artista: "));
        artistas.get(indice).setNacionalidade(IO.readln("Digite nova nacionalidade"));
        menuMusica.inicio(artistas.get(indice));
    }

    public void remover() {
        listar();
        int indice = Integer.parseInt(IO.readln("Digite um numero para remover"));
        artistas.remove(indice);
    }

}