package org.example.patterns.factory.usuario;

import org.example.models.Usuario;
import org.example.models.UsuarioClasico;

public class UsuarioClasicoFactory extends UsuarioFactory{
    @Override
    public Usuario crearUsuario(String nombreUsuario, String contrasenia,
                                String email, String nombreCompleto) {
        return new UsuarioClasico(nombreUsuario, contrasenia, email, nombreCompleto);
    };
}
