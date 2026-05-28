package org.example.patterns.factory.elemento;

import org.example.catalog.Prioridad;
import org.example.models.Tarea;

public class TareaFactory {

    public Tarea crear(
            String titulo,
            String descripcion,
            String creador,
            Prioridad prioridad
    ) {

        return new Tarea(
                titulo,
                descripcion,
                creador,
                prioridad
        );
    }
}