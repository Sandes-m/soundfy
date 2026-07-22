package com.sandes.soundfy.service;

import com.sandes.soundfy.model.Artista;
import com.sandes.soundfy.model.Musica;
import com.sandes.soundfy.repository.MusicaRepository;
import com.sandes.soundfy.utils.JsonService;
import com.sandes.soundfy.utils.JsonServiceImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public class MusicaService {

    private static final Logger log = LoggerFactory.getLogger(MusicaService.class);
    private MusicaRepository musicaRepository;
    JsonService conversor = new JsonServiceImpl();

    public MusicaService(MusicaRepository musicaRepository) {
        this.musicaRepository = musicaRepository;
    }

    public Musica salvarMusica (String musicaInput, Artista artistaDaMusica) {

        if (musicaInput == null || musicaInput.isBlank()) {
            throw new IllegalArgumentException("O nome da Música não pode ser vazio. Digite Novamente!");
        }

        String nomeLimpo = musicaInput.trim();

        Optional<Musica> musicaNoDB = musicaRepository.findByNomeIgnoreCase(nomeLimpo);
        if (musicaNoDB.isPresent()) {
            log.info("A música '{}' já está salva!", nomeLimpo);
            return musicaNoDB.get();
        }

        log.info("Salvando '{}' de '{}'...", nomeLimpo, artistaDaMusica.getNome());

        CompletableFuture<String> buscaAlbum = CompletableFuture.supplyAsync(() ->
                AiClient.bucarNomeAlbum(nomeLimpo, artistaDaMusica.getNome()));

        CompletableFuture<LocalDate> buscalancamento = CompletableFuture.supplyAsync(() ->
                AiClient.buscarDataLancamento(nomeLimpo, artistaDaMusica.getNome()));

        CompletableFuture.allOf(buscaAlbum, buscalancamento).join();

        Musica novaMusica = new Musica(nomeLimpo, buscaAlbum.join(), buscalancamento.join(), artistaDaMusica);
        Musica musicaSalva = musicaRepository.save(novaMusica);

        log.info("Música '{}' salva com ID: '{}'!", musicaSalva.getNome(), musicaSalva.getId());

        return musicaSalva;
    }

    public List<String> pesquisarMusicas(String musicaInput) {
        String nomeLimpo = musicaInput.trim();
        String json = AiClient.buscaDeMusicas(nomeLimpo);

        List<String> musicasEncontradas = conversor.obterLista(json, String.class);

        return musicasEncontradas;
    }

    public List<Musica> musicasNoDB() {
        return musicaRepository.findAll();
    }

    public List<String> musicasDoArtistaDB(Artista artistaInput) {
        return musicaRepository.buscarMusicasDoArtista(artistaInput);
    }

    public void musicasDoArtistaAI(String artistaInput) {
        System.out.println(AiClient.pesquisarMusicasArtista(artistaInput));
    }

}
