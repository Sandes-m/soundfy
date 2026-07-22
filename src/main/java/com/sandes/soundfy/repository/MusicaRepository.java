package com.sandes.soundfy.repository;

import com.sandes.soundfy.model.Artista;
import com.sandes.soundfy.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MusicaRepository extends JpaRepository<Musica, UUID> {

    Optional<Musica> findByNomeIgnoreCase(String musicaInput);

    @Query("SELECT m.nome FROM Artista a JOIN a.musicas m WHERE a = :artistaInput")
    List<String> buscarMusicasDoArtista(Artista artistaInput);

}
