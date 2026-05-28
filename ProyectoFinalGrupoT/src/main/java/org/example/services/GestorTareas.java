package org.example.services;

import org.example.models.Tarea;
import org.example.patterns.strategy.ordenamiento.EstrategiaOrdenamiento;

import java.util.ArrayList;
import java.util.List;

public class GestorTareas {

    // Atributos
    private List<Tarea> tareas;
    private EstrategiaOrdenamiento estrategia;

    // Constructores
    public GestorTareas() {
        tareas = new ArrayList<Tarea>();
    }
    public GestorTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }

    // Getter / Setter
    public List<Tarea> getTareas() {
        return tareas;
    }
    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }
    public void setEstrategia(EstrategiaOrdenamiento estrategia) {
        this.estrategia = estrategia;
    }

    // Metodos
    public boolean guardarTarea(Tarea tarea) {
        if (tarea == null) {
            return false;
        } else {
            this.tareas.add(tarea);
            return true;
        }
    }

    public void ordenar() {
        if (estrategia == null) {
            System.out.println("No se encontró estrategia de ordenamiento");
            return;
        }
        estrategia.ordenar(tareas);
    }

}