package com.sandes.soundfy.controller;

import com.sandes.soundfy.model.Artista;
import com.sandes.soundfy.model.Musica;
import com.sandes.soundfy.service.ArtistaService;
import com.sandes.soundfy.service.MusicaService;
import org.springframework.stereotype.Component;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class CliController {

    private static final Scanner entrada = new Scanner(System.in);
    private final ArtistaService artistaService;
    private final MusicaService musicaService;

    public CliController(ArtistaService artistaService, MusicaService musicaService) {
        this.artistaService = artistaService;
        this.musicaService = musicaService;
    }

    private void exibirMenu() {

        String menu = """
                 \n=================================================
                             🎵 SOUNDMATCH CATALOG 🎵
                 =================================================
                 Selecione uma opção:
                 
                 1 - Salvar um Artista
                 2 - Salvar uma Música
                 3 - Listar Músicas Salvas
                 4 - Listar Músicas de um Artista
                 5 - Pesquisar Sobre um Artista
                 
                 0 - Para Sair
                 
                """;

        System.out.println(menu);

    }

    private int leituraInput() {

        try {
            int opcao = entrada.nextInt();
            entrada.nextLine();
            return opcao;
        } catch (InputMismatchException e) {
            entrada.nextLine();
            return -1;
        }

    }

    public void iniciarAplicacao() {

        int opcao = -1;

        while (opcao != 0) {
            exibirMenu();
            opcao = leituraInput();


            switch (opcao) {
                case 1:
                    cadastrarArtista();
                    break;
                case 2:
                    cadastrarMusica();
                    break;
                case 3:
                    listarMusicasSalvas();
                    break;
                case 4:
                    listarMusicasDoArtista();
                    break;
                case 5:
                    pesquisarSobreOArtista(); 
                    break;
                case 0:
                    System.out.println("Saindo...\n");
                    break;
                default:
                    System.out.println("Opção inválida! Digite novamente...");

            }
        }

    }

    private void cadastrarArtista() {
        System.out.println("Digite o nome do artista: ");
        String artistaInput = entrada.nextLine();

        if (artistaInput.isBlank()) {
            System.out.println("Digite um nome válido!");
            return;
        }

        artistaService.salvarArtista(artistaInput);
    }

    private void cadastrarMusica() {
        System.out.println("Digite o nome da música: ");
        String musicaInput = entrada.nextLine();

        List<String> musicasEncontradas = musicaService.pesquisarMusicas(musicaInput);

        if (musicasEncontradas.isEmpty()) {
            System.out.println("Nenhuma música com esse nome foi encontrada!");
            return;
        }

        System.out.println("Escolha uma das seguintes opções: ");
        for (int i = 0; i < musicasEncontradas.size(); i++) {
            System.out.println((i + 1) +  " - " + musicasEncontradas.get(i));
        }

        int opcaoEscolhida = leituraInput();
        if (opcaoEscolhida < 1 || opcaoEscolhida > musicasEncontradas.size()) {
            System.out.println("Opção inválida!");
            return;
        }

        String musicaEscolhida = musicasEncontradas.get(opcaoEscolhida - 1);
        String[] musicaEArtista = musicaEscolhida.split(" - ");
        String musica = musicaEArtista[0];
        String artista = musicaEArtista[1];

        Artista salvandoArtista = artistaService.salvarArtista(artista);
        musicaService.salvarMusica(musica, salvandoArtista);

    }

    private void listarMusicasSalvas() {

        System.out.println("Listando músicas salvas: \n");

        List<Musica> musicasSalvas = musicaService.musicasNoDB();

        musicasSalvas.forEach(m ->
                System.out.println("Música: " + m.getNome() + " - " + m.getArtista().getNome()));

    }

    private void listarMusicasDoArtista() {

        System.out.println("Digite o nome do artista: ");
        String artistaInput = entrada.nextLine().trim();

        if (artistaInput.isBlank()) {
            System.out.println("Digite um nome válido!");
            return;
        }

        System.out.println("""
                \nEscolha uma das seguintes (Opções):
                
                1 - Listar músicas salvas do artista
                2 - Pesquisar músicas do artista
                
                """);

        int opcaoEscolhida = entrada.nextInt();
        entrada.nextLine();

        if (opcaoEscolhida < 1 || opcaoEscolhida > 2) {
            System.out.println("Opção inválida! Digite Novamente...");
            return;
        }

        if (opcaoEscolhida == 1) {
            Optional<Artista> artistaBuscado = artistaService.buscarArtistaPorNome(artistaInput);

            if (artistaBuscado.isPresent()) {
                List<String> musicasDoDB = musicaService.musicasDoArtistaDB(artistaBuscado.get());
                System.out.println(musicasDoDB + " - " + artistaBuscado.get().getNome());
            } else {
                System.out.println("Nenhuma música do(a) artista foi encontrada salva!");
            }

        } else {
            musicaService.musicasDoArtistaAI(artistaInput);
        }

    }

    private void pesquisarSobreOArtista() {
        System.out.println("Digite o nome do artista que deseja pesquisar: ");
        String artista = entrada.nextLine();

        if (artista.isBlank()) {
            System.out.println("Digite um nome válido!");
            return;
        }

        artistaService.buscarBioArtista(artista);
    }

}
