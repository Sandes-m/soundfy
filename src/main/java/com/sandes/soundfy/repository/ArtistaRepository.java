package com.sandes.soundfy.repository;

import com.sandes.soundfy.model.Artista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ArtistaRepository extends JpaRepository<Artista, UUID> {

    Optional<Artista> findByNomeIgnoreCase(String artista);

}
