package org.example.models;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class Elemento {

    // Atributos
    private final String id;
    private String titulo;
    private String descripcion;
    protected String usuarioCreador;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaModificacion;

    // Constructor
    public Elemento(String titulo, String descripcion, String usuarioCreador) {
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("El título no puede estar vacío");
        if (descripcion == null || descripcion.trim().isEmpty())
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        if (usuarioCreador == null || usuarioCreador.trim().isEmpty())
            throw new IllegalArgumentException("El nombre del usuario creador no puede estar vacío");

        this.id = UUID.randomUUID().toString();
        this.titulo = titulo.trim();
        this.descripcion = descripcion.trim();
        this.usuarioCreador = usuarioCreador.trim();
        this.fechaCreacion = LocalDateTime.now();
        this.fechaModificacion = LocalDateTime.now();
    }

    // Getter / Setter
    public String getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getUsuarioCreador() { return usuarioCreador; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public LocalDateTime getFechaModificacion() { return fechaModificacion; }

    public void setTitulo(String titulo) {
        if (titulo == null || titulo.trim().isEmpty())
            throw new IllegalArgumentException("El título no puede estar vacío");
        this.titulo = titulo.trim();
        actualizarFechaModificacion();
    }

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty())
            throw new IllegalArgumentException("La descripción no puede estar vacía");
        this.descripcion = descripcion.trim();
        actualizarFechaModificacion();
    }

    // Metodos
    protected void actualizarFechaModificacion() {
        this.fechaModificacion = LocalDateTime.now();
    }

    public abstract String getTipo();
    public abstract String getInfoAdicional();

    @Override
    public String toString() {
        return String.format("[%s] %s - %s", getTipo(), titulo, getInfoAdicional());
    }
}