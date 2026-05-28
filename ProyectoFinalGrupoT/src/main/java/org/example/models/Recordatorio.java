package org.example.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Recordatorio extends Elemento{

    // Atributos
    private LocalDateTime fechaHora;
    private String icono;
    private boolean notificado;
    private boolean colaborativo;
    private List<String> usuariosCompartidos;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    // Constructores
    public Recordatorio(String titulo, String descripcion, String usuarioCreador, LocalDateTime fechaHora) {
        this(titulo, descripcion, usuarioCreador, fechaHora, false);
    }

    public Recordatorio(String titulo, String descripcion, String usuarioCreador,
                        LocalDateTime fechaHora, boolean colaborativo) {
        super(titulo, descripcion, usuarioCreador);
        if (fechaHora == null) throw new IllegalArgumentException("La fecha/hora no puede ser nula");
        if (fechaHora.isBefore(LocalDateTime.now()))
            throw new IllegalArgumentException("La fecha/hora no puede ser en el pasado");

        this.fechaHora = fechaHora;
        this.icono = "ALERTA";
        this.notificado = false;
        this.colaborativo = colaborativo;
        this.usuariosCompartidos = new ArrayList<>();
    }

    // Getter / Setter
    public LocalDateTime getFechaHora() { return fechaHora; }
    public String getIcono() { return icono; }
    public boolean isNotificado() { return notificado; }
    public boolean isColaborativo() { return colaborativo; }

    public List<String> getUsuariosCompartidos() { return new ArrayList<>(usuariosCompartidos); }

    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null) throw new IllegalArgumentException("La fecha/hora no puede ser nula");
        if (fechaHora.isBefore(LocalDateTime.now()))
            throw new IllegalArgumentException("La fecha/hora no puede ser en el pasado");
        this.fechaHora = fechaHora;
        this.notificado = false;
        actualizarFechaModificacion();
    }

    public void setIcono(String icono) {
        if (icono != null && !icono.trim().isEmpty()) this.icono = icono.trim();
        actualizarFechaModificacion();
    }

    // Metodos
    public void compartirConUsuario(String nombreUsuario) {
        if (!colaborativo)
            throw new IllegalStateException("Este recordatorio no es colaborativo");
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty())
            throw new IllegalArgumentException("El nombre de usuario no puede estar vacío");
        if (nombreUsuario.equals(usuarioCreador))
            throw new IllegalArgumentException("No puedes compartir el recordatorio contigo mismo");
        if (usuariosCompartidos.contains(nombreUsuario))
            throw new IllegalArgumentException("El recordatorio ya está compartido con este usuario");

        usuariosCompartidos.add(nombreUsuario);
        actualizarFechaModificacion();

        System.out.printf("[THREAD: %s] Recordatorio '%s' compartido con %s%n",
                Thread.currentThread().getName(), getTitulo(), nombreUsuario);
    }

    public boolean estaCompartidoCon(String nombreUsuario) {
        return usuariosCompartidos.contains(nombreUsuario);
    }

    public void marcarComoNotificado() {
        this.notificado = true;
        actualizarFechaModificacion();
    }

    public boolean estaProximo(int minutos) {
        LocalDateTime ahora = LocalDateTime.now();
        LocalDateTime limite = ahora.plusMinutes(minutos);
        return fechaHora.isAfter(ahora) && fechaHora.isBefore(limite) && !notificado;
    }

    public boolean estaVencido() {
        return fechaHora.isBefore(LocalDateTime.now()) && !notificado;
    }

    @Override
    public String getTipo() { return colaborativo ? "RECORDATORIO_COLABORATIVO" : "RECORDATORIO"; }

    @Override
    public String getInfoAdicional() {
        String base = String.format("Fecha: %s", fechaHora.format(FORMATTER));
        if (colaborativo) {
            base += String.format(" | Compartido con: %d usuarios", usuariosCompartidos.size());
        }
        return base;
    }
}