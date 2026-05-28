package org.example.threads;

import org.example.services.GestorTareas;

// Implementar de la interfaz Runnable
public class OrdenamientoAutomatico implements Runnable {

    // Crear los atributos que referencian al GestorTareas y el nombre de la estrategia activa
    private GestorTareas gestorTareas;
    private String nombreEstrategia;

    // Constructor
    public OrdenamientoAutomatico(GestorTareas gestorTareas, String nombreEstrategia) {
        this.gestorTareas = gestorTareas;
        this.nombreEstrategia = nombreEstrategia;
    }

    // Sobreescribir el metodo run()
    @Override
    public void run() {

        // Imprimir inicio del ordenamiento automático con la estrategia activa
        System.out.println("\n[THREAD: " + Thread.currentThread().getName() + "] Iniciando ordenamiento automático");
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Estrategia activa: " + nombreEstrategia);
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Tareas a ordenar: " + gestorTareas.getTareas().size());

        try {
            // Simulación del tiempo de procesamiento del ordenamiento
            Thread.sleep(1000);

            // Ejecutar el ordenamiento usando la estrategia configurada en el gestor
            gestorTareas.ordenar();

        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println("Ordenamiento interrumpido");
        }

        // Confirmar el resultado del ordenamiento
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Ordenamiento completado");
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Orden resultante:");
        gestorTareas.getTareas().forEach(t ->
                System.out.println("[THREAD: " + Thread.currentThread().getName() + "]   → " + t.getTitulo() +
                        " | " + t.getPrioridad().getNombre() + " | " + t.getEstado().getNombre())
        );
        System.out.println();
    }
}
