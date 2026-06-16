import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        SpotifyController spotify = new SpotifyController();

        int opcao;

        do {

            System.out.println("\n===== SPOTIFY SIMPLES =====");
            System.out.println("1 - Adicionar música");
            System.out.println("2 - Listar músicas");
            System.out.println("3 - Tocar música");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    System.out.print("Título: ");
                    String titulo = scanner.nextLine();

                    System.out.print("Artista: ");
                    String artista = scanner.nextLine();

                    spotify.adicionarMusica(titulo, artista);

                    System.out.println("Música adicionada!");
                    break;

                case 2:
                    spotify.listarMusicas();
                    break;

                case 3:

                    spotify.listarMusicas();

                    System.out.print("\nNúmero da música: ");
                    int indice = scanner.nextInt();

                    spotify.tocarMusica(indice - 1);
                    break;

                case 0:
                    System.out.println("Encerrando Spotify...");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);

        scanner.close();
    }
}