package com.exemplo.sounds.principal;

import com.exemplo.sounds.model.Artista;
import com.exemplo.sounds.model.Musica;
import com.exemplo.sounds.model.TipoArtista;
import com.exemplo.sounds.repository.ArtistaRepository;
import com.exemplo.sounds.repository.MusicaRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;


public class Principal {

    Scanner leitura = new Scanner(System.in);

    private final ArtistaRepository artistaRepository;

    private final MusicaRepository musicaRepository;


    public Principal(ArtistaRepository artistaRepository, MusicaRepository musicaRepository) {

        this.artistaRepository = artistaRepository;
        this.musicaRepository = musicaRepository;
    }

    public void exibeMenu() {
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - Cadastrar artista
                    2 - Cadastrar musica
                    3 - Lista musica
                    4 - Buscar musica por artista
                    0 - Sair                                 
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    CadastrarArtista();
                    break;
                case 2:
                    cadastrarMusica();
                    break;
                case 3:
                    listarMusica();
                    break;
                case 4:
                    buscarMusicaPorArtista();
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }
    }

    private void buscarMusicaPorArtista() {
        System.out.println("Informe o nome do artista:");
        String nome = leitura.nextLine();
        Optional<Artista> artistaEncontrado = artistaRepository.findByNomeContainingIgnoreCase(nome);
        if (artistaEncontrado.isPresent()) {
            Artista artista = artistaEncontrado.get();

            System.out.println("Artista: " + artista.getNome());
            System.out.println("Músicas:");

            artista.getMusicas().forEach(m ->
                    System.out.println("- " + m.getNome() + " (Álbum: " + m.getAlbum() + ")")
            );

        }else {
            System.out.println("Artista não encontrado");
        }
    }

    private void listarMusica() {
        System.out.println("Lista de musicas:");
        List<Musica> musicas = musicaRepository.findAll();
        musicas.forEach(m -> {

            String nomesArtistas = m.getArtista()
                    .stream()
                    .map(Artista::getNome)
                    .reduce((a, b) -> a + ", " + b)
                    .orElse("Sem artista");

            System.out.println("Música: " + m.getNome() +
                    " | Álbum: " + m.getAlbum() +
                    " | Artista(s): " + nomesArtistas);
        });


    }

    private void cadastrarMusica() {
        System.out.println("Cadastrar Musica - informe o nome:");
        String nome = leitura.nextLine();

        System.out.println("Informe o álbum:");
        String album = leitura.nextLine();

        System.out.println("A quantidade de artistas presentes na música:");
        int qtd = leitura.nextInt();
        leitura.nextLine();

        Musica musica = new Musica();
        musica.setNome(nome);
        musica.setAlbum(album);

        for (int i = 0; i < qtd; i++) {
            System.out.println("Informe o nome do artista " + (i + 1) + ":");
            String nomeArtista = leitura.nextLine();


            Optional<Artista> artistaVerificado = artistaRepository.findByNomeContainingIgnoreCase(nomeArtista);
            if (artistaVerificado.isPresent()) {
                Artista artistaEncontrado = artistaVerificado.get();
                musica.getArtista().add(artistaEncontrado);
            } else {
                System.out.println("Artista '" + nomeArtista + "' não encontrado. Cadastre-o primeiro!");
            }
        }

        if (!musica.getArtista().isEmpty()) {
            musicaRepository.save(musica);
        }


    }

    private void CadastrarArtista() {
        System.out.println("Informe o nome do artista:");
        String nome = leitura.nextLine();
        System.out.println("Informe o tipo do artista");
        String tipo = leitura.nextLine();
        Artista artista = new Artista();
        artista.setNome(nome);
        TipoArtista tipoEnum = TipoArtista.fromString(tipo);
        artista.setTipo(tipoEnum);
        artistaRepository.save(artista);

    }


}
