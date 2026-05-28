package org.example.services;

import org.example.models.Elemento;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GestorElementos {

    protected List<Elemento> elementos;

    public GestorElementos() {

        this.elementos = new ArrayList<>();
    }

    public boolean agregarElemento(Elemento elemento) {

        if (elemento == null) {

            return false;
        }

        return elementos.add(elemento);
    }

    public boolean eliminarElemento(UUID id) {

        return elementos.removeIf(
                e -> e.getId().equals(id)
        );
    }

    public Elemento buscarPorId(UUID id) {

        for (Elemento elemento : elementos) {

            if (elemento.getId().equals(id)) {

                return elemento;
            }
        }

        return null;
    }

    public List<Elemento> getElementos() {

        return elementos;
    }

    public int cantidadElementos() {

        return elementos.size();
    }
}