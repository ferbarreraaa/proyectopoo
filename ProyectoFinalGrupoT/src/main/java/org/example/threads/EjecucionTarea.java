package org.example.threads;

import org.example.models.Tarea;
import org.example.models.Usuario;
import org.example.catalog.Estado;

public class EjecucionTarea implements Runnable {

    // Crear los atributos que referencian a la Tarea y al Usuario responsable
    private Tarea tarea;
    private Usuario usuario;

    // Constructor
    public EjecucionTarea(Tarea tarea, Usuario usuario) {
        this.tarea = tarea;
        this.usuario = usuario;
    }

    // Sobreescribir el metodo run()
    @Override
    public void run() {

        // Imprimir qué tarea se está ejecutando y quién la inició
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Iniciando tarea: " + tarea.getTitulo());
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Responsable: " + usuario.getNombreUsuario());

        // Cambiar estado a EN_PROGRESO
        tarea.cambiarEstado(Estado.EN_PROGRESO);

        try {
            // Simulación del tiempo de ejecución de la tarea
            System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Procesando: " + tarea.getTitulo());
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println("Ejecución interrumpida: " + tarea.getTitulo());
        }

        // Marcar la tarea como completada al finalizar
        tarea.cambiarEstado(Estado.COMPLETADA);
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Tarea finalizada: " + tarea.getTitulo());

        // Lanzar notificación de cambio de estado en un nuevo hilo
        Thread hiloNotificacion = new Thread(
                new NotificacionCambioEstado(tarea, usuario),
                "Notificacion-" + tarea.getTitulo()
        );
        hiloNotificacion.start();
    }
}