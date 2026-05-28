package org.example.models;

import org.example.catalog.Prioridad;
import org.example.services.GestorTareas;
import org.example.patterns.factory.elemento.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public abstract class Usuario implements Autenticable {

    // Atributos
    private final String id;
    private String nombreUsuario;
    private String contrasena;
    private String email;
    private String nombreCompleto;
    private LocalDateTime fechaRegistro;
    private boolean sesionActiva;
    private LocalDateTime ultimoAcceso;
    private List<Tarea> tareas;
    private List<Recordatorio> recordatorios;


    // Constructor
    public Usuario(String nombreUsuario, String contrasena, String email, String nombreCompleto) {
        if (nombreUsuario == null || nombreUsuario.trim().isEmpty())
            throw new IllegalArgumentException("El nombre de usuario no puede estar vacío");
        if (contrasena == null || contrasena.isEmpty())
            throw new IllegalArgumentException("La contraseña no puede estar vacía");
        if (email == null || email.trim().isEmpty())
            throw new IllegalArgumentException("El email no puede estar vacío");
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty())
            throw new IllegalArgumentException("El nombre completo no puede estar vacío");

        this.id = UUID.randomUUID().toString();
        this.nombreUsuario = nombreUsuario.trim().toLowerCase();
        this.contrasena = contrasena;
        this.email = email.trim().toLowerCase();
        this.nombreCompleto = nombreCompleto.trim();
        this.fechaRegistro = LocalDateTime.now();
        this.sesionActiva = false;
        this.ultimoAcceso = null;
        this.tareas = new ArrayList<>();
        this.recordatorios = new ArrayList<>();
    }

    // Getter / Setter
    public String getId() { return id; }
    public String getNombreUsuario() { return nombreUsuario; }
    public String getEmail() { return email; }
    public String getNombreCompleto() { return nombreCompleto; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public LocalDateTime getUltimoAcceso() { return ultimoAcceso; }
    public List<Tarea> getTareas() { return new ArrayList<>(tareas); }
    public List<Recordatorio> getRecordatorios() {return recordatorios;    }

    // Metodos abstractos
    public abstract String getTipoUsuario();
    public abstract int getLimiteTareasActivas();
    public abstract boolean puedeCompartirConMultiplesUsuarios();
    public abstract boolean puedeCrearRecordatoriosColaborativos();

    // Metodos
    public Tarea crearTarea(
            String titulo,
            String descripcion,
            String nombreUsuario,
            Prioridad prioridad
    ) {

        TareaFactory factory = new TareaFactory();

        Tarea tarea = factory.crear(
                titulo,
                descripcion,
                nombreUsuario,
                prioridad
        );

        tareas.add(tarea);

        return tarea;
    }

    public boolean guardarTarea(GestorTareas gestor, Tarea tarea) {
        if (gestor == null || tarea == null) return false;
        tareas.add(tarea);
        return gestor.guardarTarea(tarea);
    }

    public Recordatorio crearRecordatorio(
            String titulo,
            String descripcion,
            LocalDateTime fecha
    ) {

        RecordatorioFactory factory =
                new RecordatorioFactory();

        Recordatorio recordatorio =
                factory.crear(
                        titulo,
                        descripcion,
                        nombreUsuario,
                        fecha
                );

        recordatorios.add(recordatorio);

        return recordatorio;
    }

    @Override
    public boolean autenticar(String nombreUsuario, String contrasena) {
        if (this.nombreUsuario.equals(nombreUsuario.trim().toLowerCase()) && this.contrasena.equals(contrasena)) {
            this.sesionActiva = true;
            this.ultimoAcceso = LocalDateTime.now();
            return true;
        }
        return false;
    }

    @Override
    public void cerrarSesion() {
        this.sesionActiva = false;
    }

    @Override
    public boolean sesionActiva() {
        return sesionActiva;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", getTipoUsuario(), nombreCompleto, nombreUsuario);
    }
}