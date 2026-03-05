package com.developer.EventClean.core.enums;

public enum TypeEvent {
    MUSICA("Música"),
    WORKSHOP("Workshop"),
    FEIRA("Feira"),
    CONGRESSO("Congresso"),
    SEMINARIO("Seminário");

    String nome;

    TypeEvent(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}
