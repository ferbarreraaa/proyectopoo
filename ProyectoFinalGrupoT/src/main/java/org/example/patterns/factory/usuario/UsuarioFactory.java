package org.example.patterns.factory.usuario;

import org.example.models.Usuario;

public abstract class UsuarioFactory {
    //Implementando Factory Method
    public abstract Usuario crearUsuario(String nombreUsuario, String contrasenia,
                                         String email, String nombreCompleto);
}
