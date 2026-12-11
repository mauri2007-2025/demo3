package com.tareas.modelo;

public enum Prioridad {
    BAJA(1, "Baja"),
    MEDIA(2, "Media"),
    ALTA(3, "Alta");

    private final int valor;
    private final String etiqueta;

    Prioridad(int valor, String etiqueta) {
        this.valor = valor;
        this.etiqueta = etiqueta;
    }

    public int getValor() {
        return valor;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}