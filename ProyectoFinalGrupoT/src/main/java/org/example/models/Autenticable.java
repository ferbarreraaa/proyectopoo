package org.example.models;

public interface Autenticable {
    boolean autenticar(String nombreUsuario, String contrasena); //Verifica si las credenciales estan correctas
    void cerrarSesion(); //Cierra sesión del usuario
    boolean sesionActiva(); // Verifica si ya hay una sesión activa
}
