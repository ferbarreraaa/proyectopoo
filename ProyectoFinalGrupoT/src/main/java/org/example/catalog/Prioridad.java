package org.example.catalog;

public enum Prioridad {
    ALTA("Alta", "rojo"),
    MEDIA("Media", "naranja"),
    BAJA("Baja", "verde");

    private final String nombre;
    private final String color;

    Prioridad(String nombre, String color) {
        this.nombre = nombre;
        this.color = color;
    }

    public String getNombre() { return nombre; }
    public String getColor() { return color; }

    @Override
    public String toString() { return nombre; }
}