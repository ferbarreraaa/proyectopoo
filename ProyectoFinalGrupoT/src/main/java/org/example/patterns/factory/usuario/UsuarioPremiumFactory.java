package org.example.patterns.factory.usuario;

import org.example.models.Usuario;
import org.example.models.UsuarioPremium;

public class UsuarioPremiumFactory extends UsuarioFactory{
    @Override
    public Usuario crearUsuario(String nombreUsuario, String contrasenia,
                                String email, String nombreCompleto) {
        return new UsuarioPremium(nombreUsuario, contrasenia, email, nombreCompleto);
    };
}