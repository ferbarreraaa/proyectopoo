package org.example.patterns.strategy.ordenamiento;

import org.example.models.Tarea;
import org.example.catalog.Estado;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrdenarPorEstado implements EstrategiaOrdenamiento {

    @Override
    public List<Tarea> ordenar(List<Tarea> tareas) {
        Map<Estado, Integer> ordenEstado = new HashMap<>();
        ordenEstado.put(Estado.PENDIENTE, 1);
        ordenEstado.put(Estado.EN_PROGRESO, 2);
        ordenEstado.put(Estado.COMPLETADA, 3);
        ordenEstado.put(Estado.CANCELADA, 4);

        List<Tarea> tareasOrdenadas = new ArrayList<>(tareas);
        tareasOrdenadas.sort((t1, t2) -> {
            int orden1 = ordenEstado.getOrDefault(t1.getEstado(), 0);
            int orden2 = ordenEstado.getOrDefault(t2.getEstado(), 0);
            return Integer.compare(orden1, orden2);
        });
        return tareasOrdenadas;
    }
}
