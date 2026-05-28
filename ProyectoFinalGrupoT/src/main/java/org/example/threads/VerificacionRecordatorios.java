package org.example.threads;

import org.example.models.Recordatorio;
import org.example.models.Usuario;

import java.util.List;

// Implementar de la interfaz Runnable
public class VerificacionRecordatorios implements Runnable {

    // Crear los atributos que referencian a los recordatorios y al Usuario
    private List<Recordatorio> recordatorios;
    private Usuario usuario;
    private int minutosAnticipacion;

    // Constructor
    public VerificacionRecordatorios(List<Recordatorio> recordatorios, Usuario usuario, int minutosAnticipacion) {
        this.recordatorios = recordatorios;
        this.usuario = usuario;
        this.minutosAnticipacion = minutosAnticipacion;
    }

    // Sobreescribir el metodo run()
    @Override
    public void run() {

        // Imprimir inicio de verificación para el usuario
        System.out.println("\n[THREAD: " + Thread.currentThread().getName() + "] Iniciando verificación de recordatorios para: " + usuario.getNombreUsuario());

        try {
            // Revisar cada recordatorio del usuario
            for (Recordatorio recordatorio : recordatorios) {
                System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Verificando: " + recordatorio.getTitulo());
                Thread.sleep(800);

                // Alertar si el recordatorio está próximo a vencer
                if (recordatorio.estaProximo(minutosAnticipacion)) {
                    System.out.println("[THREAD: " + Thread.currentThread().getName() + "] ⚠ ALERTA: '" + recordatorio.getTitulo() + "' está próximo a vencer");
                    System.out.println("[THREAD: " + Thread.currentThread().getName() + "]   Notificando a: " + usuario.getNombreUsuario());
                    recordatorio.marcarComoNotificado();

                    // Alertar si el recordatorio ya venció sin notificar
                } else if (recordatorio.estaVencido()) {
                    System.out.println("[THREAD: " + Thread.currentThread().getName() + "] ✗ VENCIDO: '" + recordatorio.getTitulo() + "' ya pasó sin ser atendido");
                    recordatorio.marcarComoNotificado();

                } else {
                    System.out.println("[THREAD: " + Thread.currentThread().getName() + "] ✓ OK: '" + recordatorio.getTitulo() + "' sin novedades");
                }
            }

        } catch (InterruptedException e) {
            e.printStackTrace();
            System.out.println("Verificación interrumpida");
        }

        // Confirmar que la verificación fue completada
        System.out.println("[THREAD: " + Thread.currentThread().getName() + "] Verificación de recordatorios finalizada\n");
    }
}
