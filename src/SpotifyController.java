public class SpotifyController {

    private Playlist playlist;

    public SpotifyController() {
        playlist = new Playlist();
    }

    /*
     * PADRÃO GRASP: CONTROLLER
     *
     * A classe SpotifyController recebe as ações do usuário
     * e coordena as operações do sistema.
     *
     * Aplicação:
     * Classe: SpotifyController
     * Métodos: adicionarMusica(), listarMusicas() e tocarMusica()
     */
    public void adicionarMusica(String titulo, String artista) {
        playlist.adicionarMusica(titulo, artista);
    }

    public void listarMusicas() {
        playlist.listarMusicas();
    }

    public void tocarMusica(int indice) {

        Musica musica = playlist.buscarMusica(indice);

        if (musica != null) {
            System.out.println("\n🎵 Tocando: " + musica);
        } else {
            System.out.println("Música não encontrada.");
        }
    }
}