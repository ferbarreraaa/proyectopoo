package org.example.threads;

import org.example.models.Tarea;
import org.example.models.Usuario;

// Implementar de la interfaz Runnable
public class NotificacionCambioEstado implements Runnable {

    // Crear los atributos que referencian a la Tarea y al Usuario creador
    private Tarea tarea;
    private Usuario usuario;

    // Constructor
    public NotificacionCambioEstado(Tarea tarea, Usuario usuario) {
        this.tarea = tarea;
        this.usuario = usuario;
    }

    // Sobreescribir el metodo run()
    @Override
    public void run() {

        // Imprimir inicio de notificación por cambio de estado
        System.out.println("\n[THREAD: " + Thread.currentThread().getName() + "] ¡La tarea '" + tarea.getTitulo() + "' cambió de estado!");
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Estado actual: " + tarea.getEstado());
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Notificando al creador: " + usuario.getNombreUsuario());

        try {
            Thread.sleep(500);

            // Notificar también a cada usuario con quien se compartió la tarea
            if (tarea.getCantidadUsuariosCompartidos() > 0) {
                System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Notificando a usuarios compartidos:");
                for (String nombreUsuario : tarea.getUsuariosCompartidos()) {
                    System.out.println("[THREAD: " + Thread.currentThread().getName() + "]   → " + nombreUsuario + " notificado");
                    Thread.sleep(500);
                }
            } else {
                System.out.println("[THREAD: " + Thread.currentThread().getName() + "] No hay usuarios compartidos para notificar");
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println("Notificación interrumpida");
        }

        // Confirmar el cierre de la notificación
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Notificación de cambio de estado completada\n");
    }
}