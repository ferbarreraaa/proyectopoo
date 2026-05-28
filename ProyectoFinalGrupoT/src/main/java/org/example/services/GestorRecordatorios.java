package org.example.services;

import org.example.models.Recordatorio;

import java.util.ArrayList;
import java.util.List;

public class GestorRecordatorios extends GestorElementos {

    public boolean agregarRecordatorio(Recordatorio recordatorio) {

        return agregarElemento(recordatorio);
    }

    public List<Recordatorio> getRecordatorios() {

        List<Recordatorio> recordatorios = new ArrayList<>();

        for (var elemento : elementos) {

            if (elemento instanceof Recordatorio recordatorio) {
                recordatorios.add(recordatorio);
            }
        }

        return recordatorios;
    }

    public List<Recordatorio> obtenerProximos(int minutos) {

        List<Recordatorio> proximos = new ArrayList<>();

        for (Recordatorio recordatorio : getRecordatorios()) {

            if (recordatorio.estaProximo(minutos)) {
                proximos.add(recordatorio);
            }
        }

        return proximos;
    }

    public List<Recordatorio> obtenerVencidos() {

        List<Recordatorio> vencidos = new ArrayList<>();

        for (Recordatorio recordatorio : getRecordatorios()) {

            if (recordatorio.estaVencido()) {
                vencidos.add(recordatorio);
            }
        }

        return vencidos;
    }
}