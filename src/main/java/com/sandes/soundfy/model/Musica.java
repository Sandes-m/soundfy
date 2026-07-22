package com.sandes.soundfy.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "Musicas")
public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String nome;
    private LocalDate lancamento;
    private String album;

    @ManyToOne(optional = false)
    private Artista artista;

    public Musica() {
    }

    public Musica(String nome, String album, LocalDate lancamento, Artista artista) {
        this.nome = nome;
        this.album = album;
        this.lancamento = lancamento;
        this.artista = artista;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getLancamento() {
        return lancamento;
    }

    public void setLancamento(LocalDate lancamento) {
        this.lancamento = lancamento;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    @Override
    public String toString() {
        return
                "Música: " + nome +
                        " Album: " + album +
                        " Lançamento: " + lancamento;
    }
}
