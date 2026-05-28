package org.example.patterns.strategy.ordenamiento;

import org.example.models.Tarea;
import org.example.catalog.Prioridad;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrdenarPorPrioridad implements EstrategiaOrdenamiento {

    @Override
    public List<Tarea> ordenar(List<Tarea> tareas) {
        Map<Prioridad, Integer> ordenPrioridad = new HashMap<>();
        ordenPrioridad.put(Prioridad.ALTA, 1);
        ordenPrioridad.put(Prioridad.MEDIA, 2);
        ordenPrioridad.put(Prioridad.BAJA, 3);

        List<Tarea> tareasOrdenadas = new ArrayList<>(tareas);
        tareasOrdenadas.sort((t1, t2) -> {
            int orden1 = ordenPrioridad.getOrDefault(t1.getPrioridad(), 0);
            int orden2 = ordenPrioridad.getOrDefault(t2.getPrioridad(), 0);
            return Integer.compare(orden1, orden2);
        });
        return tareasOrdenadas;
    }
}