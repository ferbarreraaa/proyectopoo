package org.example.patterns.strategy.ordenamiento;

import org.example.models.Tarea;
import java.util.List;

public class GestorOrdenamiento {
    // Atributo
    private EstrategiaOrdenamiento estrategia;

    // Constructor
    public GestorOrdenamiento(EstrategiaOrdenamiento estrategia) {
        this.estrategia = estrategia;
    }

    // Getter / Setter
    public EstrategiaOrdenamiento getEstrategia() {
        return estrategia;
    }

    public void establecerEstrategia(EstrategiaOrdenamiento estrategia) {
        this.estrategia = estrategia;
    }

    // Metodos
    public List<Tarea> ordenar(List<Tarea> tareas) {
        if (estrategia == null) {
            System.out.println("No se encontró estrategia de ordenamiento");
            return tareas;
        }
        estrategia.ordenar(tareas);
        return tareas;
    }
}