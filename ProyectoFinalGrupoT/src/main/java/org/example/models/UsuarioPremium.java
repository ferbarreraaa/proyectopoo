package org.example.models;

public class UsuarioPremium extends Usuario {
    //Atributos
    private static final int LIMITE_TAREAS_ACTIVAS = Integer.MAX_VALUE;

    //Constructor
    public UsuarioPremium(String nombreUsuario, String contrasena, String email, String nombreCompleto) {
        super(nombreUsuario, contrasena, email, nombreCompleto);
    }

    @Override
    public String getTipoUsuario() { return "PREMIUM"; }

    @Override
    public int getLimiteTareasActivas() { return LIMITE_TAREAS_ACTIVAS; }

    @Override
    public boolean puedeCompartirConMultiplesUsuarios() { return true; }

    @Override
    public boolean puedeCrearRecordatoriosColaborativos() { return true; }
}