package org.example.patterns.factory.elemento;

import org.example.models.Recordatorio;

import java.time.LocalDateTime;

public class RecordatorioFactory {

    public Recordatorio crear(
            String titulo,
            String descripcion,
            String usuario,
            LocalDateTime fecha
    ) {

        return new Recordatorio(
                titulo,
                descripcion,
                usuario,
                fecha
        );
    }
}