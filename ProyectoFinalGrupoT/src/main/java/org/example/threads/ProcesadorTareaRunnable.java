package org.example.threads;

import org.example.catalog.Estado;
import org.example.models.Tarea;

// Implementar de la interfaz Runnable
public class ProcesadorTareaRunnable implements Runnable {

    // Crear los atributos que referencian a la clase Tarea y el tiempo de espera
    private Tarea tarea;
    private int sleepMs;

    // Constructor
    public ProcesadorTareaRunnable(Tarea tarea, int sleepMs) {
        this.tarea = tarea;
        this.sleepMs = sleepMs;
    }

    // Sobreescribir el metodo run()
    @Override
    public void run() {

        String hilo = Thread.currentThread().getName();

        System.out.println();
        System.out.println("=================================================");
        System.out.println("  HILO     : " + hilo);
        System.out.println("  TAREA    : " + tarea.getTitulo());
        System.out.println("  PRIORIDAD: " + tarea.getPrioridad().getNombre());
        System.out.println("  ESTADO   : " + tarea.getEstado().getNombre());
        System.out.println("=================================================");

        try {

            // Paso 1: Asignando recursos
            System.out.println("  [" + hilo + "] >> Paso 1/4 - Asignando recursos...");
            Thread.sleep(sleepMs);
            System.out.println("  [" + hilo + "] -- Paso 1/4 - Recursos asignados");
            System.out.println("-------------------------------------------------");

            // Paso 2: Cambiar estado a EN_PROGRESO
            System.out.println("  [" + hilo + "] >> Paso 2/4 - Cambiando estado a EN_PROGRESO...");
            Thread.sleep(sleepMs);
            if (tarea.getEstado() == Estado.PENDIENTE) {
                tarea.cambiarEstado(Estado.EN_PROGRESO);
            }
            System.out.println("  [" + hilo + "] -- Paso 2/4 - Estado actualizado: " + tarea.getEstado().getNombre());
            System.out.println("-------------------------------------------------");

            // Paso 3: Ejecutando lógica de la tarea
            System.out.println("  [" + hilo + "] >> Paso 3/4 - Ejecutando logica de la tarea...");
            Thread.sleep(sleepMs);
            System.out.println("  [" + hilo + "] -- Paso 3/4 - Logica ejecutada correctamente");
            System.out.println("-------------------------------------------------");

            // Paso 4: Finalizando y liberando recursos
            System.out.println("  [" + hilo + "] >> Paso 4/4 - Cerrando y liberando recursos...");
            Thread.sleep(sleepMs);
            if (tarea.getEstado() == Estado.EN_PROGRESO) {
                tarea.cambiarEstado(Estado.COMPLETADA);
            }
            System.out.println("  [" + hilo + "] -- Paso 4/4 - Recursos liberados");
            System.out.println("-------------------------------------------------");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("  [" + hilo + "] HILO INTERRUMPIDO: " + tarea.getTitulo());
            return;
        }

        System.out.println("=================================================");
        System.out.println("  HILO FINALIZADO : " + hilo);
        System.out.println("  TAREA           : " + tarea.getTitulo());
        System.out.println("  ESTADO FINAL    : " + tarea.getEstado().getNombre());
        System.out.println("=================================================");
        System.out.println();
    }
}