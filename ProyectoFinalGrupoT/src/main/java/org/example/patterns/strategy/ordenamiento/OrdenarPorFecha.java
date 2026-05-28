package org.example.patterns.strategy.ordenamiento;

import org.example.models.Tarea;
import java.util.ArrayList;
import java.util.List;

public class OrdenarPorFecha implements EstrategiaOrdenamiento {

    @Override
    public List<Tarea> ordenar(List<Tarea> tareas) {
        List<Tarea> tareasOrdenadas = new ArrayList<>(tareas);
        tareasOrdenadas.sort((t1, t2) -> {
            return t2.getFechaCreacion().compareTo(t1.getFechaCreacion());
        });
        return tareasOrdenadas;
    }
}
