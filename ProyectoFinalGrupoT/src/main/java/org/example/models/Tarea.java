package org.example.models;

import org.example.catalog.Estado;
import org.example.catalog.Prioridad;

import java.util.ArrayList;
import java.util.List;

public class Tarea extends Elemento{

    // Atributos
    private Estado estado;
    private Prioridad prioridad;
    private List<String> usuariosCompartidos;
    private boolean completada;

    // Constructor
    public Tarea(String titulo, String descripcion, String usuarioCreador, Prioridad prioridad) {
        super(titulo, descripcion, usuarioCreador);
        if (prioridad == null) throw new IllegalArgumentException("La prioridad no puede ser nula");

        this.estado = Estado.PENDIENTE;
        this.prioridad = prioridad;
        this.usuariosCompartidos = new ArrayList<>();
        this.completada = false;
    }

    // Getter / Setter
    public Estado getEstado() { return estado; }
    public Prioridad getPrioridad() { return prioridad; }
    public boolean esCompletada() { return completada || estado == Estado.COMPLETADA; }

    public void setPrioridad(Prioridad prioridad) {
        if (prioridad == null) throw new IllegalArgumentException("La prioridad no puede ser nula");
        this.prioridad = prioridad;
        actualizarFechaModificacion();
    }

    public List<String> getUsuariosCompartidos() {
        return new ArrayList<>(usuariosCompartidos);
    }

    public int getCantidadUsuariosCompartidos() { return usuariosCompartidos.size(); }

    // Metodos
    public void cambiarEstado(Estado nuevoEstado) {
        if (nuevoEstado == null) throw new IllegalArgumentException("El estado no puede ser nulo");
        if (this.estado == Estado.CANCELADA && nuevoEstado != Estado.PENDIENTE)
            throw new IllegalStateException("Una tarea cancelada solo puede volver a Pendiente");
        if (this.estado == Estado.COMPLETADA && nuevoEstado == Estado.CANCELADA)
            throw new IllegalStateException("Una tarea completada no puede ser cancelada");

        Estado estadoAnterior = this.estado;
        this.estado = nuevoEstado;
        if (nuevoEstado == Estado.COMPLETADA) this.completada = true;

        actualizarFechaModificacion();

        System.out.printf("[THREAD: %s] Tarea '%s' cambió de %s a %s%n",
                Thread.currentThread().getName(), getTitulo(), estadoAnterior, nuevoEstado);
    }

    public void compartirConUsuario(String nombreUsuario) {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty())
            throw new IllegalArgumentException("El nombre de usuario no puede estar vacío");
        if (nombreUsuario.equals(usuarioCreador))
            throw new IllegalArgumentException("No puedes compartir la tarea contigo mismo");
        if (usuariosCompartidos.contains(nombreUsuario))
            throw new IllegalArgumentException("La tarea ya está compartida con este usuario");

        usuariosCompartidos.add(nombreUsuario);
        actualizarFechaModificacion();

        System.out.printf("[THREAD: %s] Tarea '%s' compartida con %s%n",
                Thread.currentThread().getName(), getTitulo(), nombreUsuario);
    }

    public boolean estaCompartidaCon(String nombreUsuario) {
        return usuariosCompartidos.contains(nombreUsuario);
    }

    public boolean estaActiva() {
        return estado != Estado.COMPLETADA && estado != Estado.CANCELADA;
    }

    @Override
    public String getTipo() { return "TAREA"; }

    @Override
    public String getInfoAdicional() {
        return String.format("Prioridad: %s | Estado: %s", prioridad.getNombre(), estado.getNombre());
    }
}