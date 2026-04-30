package com.exemplo.sounds.model;

public enum TipoArtista {
    SOLO("solo"),
    DUPLA("dupla"),
    BANDA("banda");

    private String tipoUsuario;

    TipoArtista(String tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }

    public static TipoArtista fromString(String text) {
        for (TipoArtista tipo : TipoArtista.values()) {
            if (tipo.tipoUsuario.equalsIgnoreCase(text)) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Nenhum tipo encontrado para: " + text);
    }


}
