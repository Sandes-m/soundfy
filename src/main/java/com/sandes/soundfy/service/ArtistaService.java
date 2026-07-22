package com.sandes.soundfy.service;

import com.sandes.soundfy.model.Artista;
import com.sandes.soundfy.model.Genero;
import com.sandes.soundfy.repository.ArtistaRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@Service
public class ArtistaService {

    private static final Logger log = LoggerFactory.getLogger(ArtistaService.class);
    private ArtistaRepository artistaRepository;

    public ArtistaService(ArtistaRepository artistaRepository) {
        this.artistaRepository = artistaRepository;
    }

    public Artista salvarArtista(String artistaInput) {

        if (artistaInput == null || artistaInput.isBlank()) {
            throw new IllegalArgumentException("O nome do Artista não pode ser vazio. Digite Novamente!");
        }

        String nomeLimpo = artistaInput.trim();

        Optional<Artista> artistaNoDB = artistaRepository.findByNomeIgnoreCase(nomeLimpo);
        if (artistaNoDB.isPresent()) {
            log.info("O artista '{}' já está salvo!", nomeLimpo);
            return artistaNoDB.get();
        }

        log.info("Salvando '{}'... ", nomeLimpo);

        CompletableFuture<String> buscaBiografia = CompletableFuture.supplyAsync(() ->
                AiClient.obterInfoArtista(nomeLimpo));

        CompletableFuture<String> buscaGeneroMusical = CompletableFuture.supplyAsync(() ->
                AiClient.generoMusicalArtista(nomeLimpo));

        CompletableFuture<String> buscaUrlFoto = CompletableFuture.supplyAsync(() ->
                AiClient.obterFotoArtista(nomeLimpo));

        CompletableFuture.allOf(buscaBiografia, buscaGeneroMusical, buscaUrlFoto).join();

        String bioArtista = buscaBiografia.join();
        Genero generoMusical = Genero.fromGemini(buscaGeneroMusical.join());
        String fotoArtista = buscaUrlFoto.join();

        Artista novoArtista = new Artista(artistaInput, bioArtista, generoMusical, fotoArtista);
        Artista artistaSalvo = artistaRepository.save(novoArtista);

        log.info("Artista '{}' salvo com ID: '{}'!", artistaSalvo.getNome(), artistaSalvo.getId());

        return artistaSalvo;
    }

    public Optional<Artista> buscarArtistaPorNome(String artistaInput) {
        return artistaRepository.findByNomeIgnoreCase(artistaInput);
    }

    public void buscarBioArtista(String artistaInput) {
        System.out.println(AiClient.obterInfoArtista(artistaInput));
    }

}
