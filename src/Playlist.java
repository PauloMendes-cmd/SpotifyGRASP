import java.util.ArrayList;
import java.util.List;

public class Playlist {

    private List<Musica> musicas;

    public Playlist() {
        musicas = new ArrayList<>();
    }

    /*
     * PADRÃO GRASP: CREATOR
     *
     * A classe Playlist foi escolhida para criar objetos Musica,
     * pois ela é responsável por armazenar e gerenciar as músicas.
     *
     * Aplicação:
     * Classe: Playli1st
     * Método: adicionarMusica()
     */
    public void adicionarMusica(String titulo, String artista) {
        Musica musica = new Musica(titulo, artista);
        musicas.add(musica);
    }

    public void listarMusicas() {

        if (musicas.isEmpty()) {
            System.out.println("Nenhuma música cadastrada.");
            return;
        }

        for (int i = 0; i < musicas.size(); i++) {
            System.out.println((i + 1) + " - " + musicas.get(i));
        }
    }

    public Musica buscarMusica(int indice) {

        if (indice >= 0 && indice < musicas.size()) {
            return musicas.get(indice);
        }

        return null;
    }
}