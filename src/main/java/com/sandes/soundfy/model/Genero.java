package com.sandes.soundfy.model;

public enum Genero {

    POP("pop"),
    ROCK("rock"),
    RAP("rap"),
    ELETRONICA("eletronica"),
    JAZZ("jazz"),
    BLUES("blues"),
    REGGAE("reggae"),
    CLASSICA("classica"),
    COUNTRY("country"),
    REGGAETON("reggaeton"),
    SAMBA("samba"),
    PAGODE("pagode"),
    SERTANEJO("sertanejo"),
    FUNK("funk"),
    MPB("mpb"),
    FORRO("forro"),
    AXE("axe"),
    BOSSANOVA("bossanova");

    private String generoGemini;

    Genero(String generoGemini) {
        this.generoGemini = generoGemini;
    }

    public static Genero fromGemini(String texto) {
        for (Genero genero : Genero.values()) {
            if (genero.generoGemini.equalsIgnoreCase(texto.trim())) {
                return genero;
            }
        }
        throw new IllegalArgumentException("Nenhum gênero musical: " + texto + " encontrado!");
    }

}
