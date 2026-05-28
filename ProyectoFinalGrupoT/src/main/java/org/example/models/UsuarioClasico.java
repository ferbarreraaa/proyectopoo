package org.example.models;

public class UsuarioClasico extends Usuario {
    //Atributos
    private static final int LIMITE_TAREAS_ACTIVAS = 10;

    //Metodos
    public UsuarioClasico(String nombreUsuario, String contrasena, String email, String nombreCompleto) {
        super(nombreUsuario, contrasena, email, nombreCompleto);
    }

    @Override
    public String getTipoUsuario() { return "CLÁSICO"; }

    @Override
    public int getLimiteTareasActivas() { return LIMITE_TAREAS_ACTIVAS; }

    @Override
    public boolean puedeCompartirConMultiplesUsuarios() { return false; }

    @Override
    public boolean puedeCrearRecordatoriosColaborativos() { return false; }
}