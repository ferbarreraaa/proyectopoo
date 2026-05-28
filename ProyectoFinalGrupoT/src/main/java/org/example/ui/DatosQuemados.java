package org.example.ui;

import org.example.catalog.Estado;
import org.example.catalog.Prioridad;
import org.example.models.*;
import org.example.patterns.factory.usuario.UsuarioClasicoFactory;
import org.example.patterns.factory.usuario.UsuarioFactory;
import org.example.patterns.factory.usuario.UsuarioPremiumFactory;
import org.example.patterns.strategy.ordenamiento.*;
import org.example.services.GestorRecordatorios;
import org.example.services.GestorTareas;
import org.example.threads.NotificacionCambioEstado;
import org.example.threads.OrdenamientoAutomatico;
import org.example.threads.ProcesadorTareaRunnable;
import org.example.threads.VerificacionRecordatorios;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class DatosQuemados {

    public static void cargarDatos() {

        System.out.println("=== PRUEBA DEL SISTEMA DE GESTIÓN DE TAREAS (DATOS QUEMADOS) ===\n");

        UsuarioFactory clasicoFactory = new UsuarioClasicoFactory();
        UsuarioFactory premiumFactory = new UsuarioPremiumFactory();

        Usuario usuarioClasico = clasicoFactory.crearUsuario(
                "juan123",
                "pass123",
                "juan@email.com",
                "Juan Pérez"
        );

        Usuario usuarioPremium = premiumFactory.crearUsuario(
                "maria_p",
                "pass456",
                "maria@email.com",
                "María Gómez"
        );

        Usuario usuarioClasico2 = clasicoFactory.crearUsuario(
                "pedro_l",
                "pass789",
                "pedro@email.com",
                "Pedro López"
        );


// ============================================================
// USUARIOS
// ============================================================
        System.out.println("--- Usuarios creados ---");

        System.out.println(usuarioClasico);
        System.out.println(usuarioPremium);
        System.out.println(usuarioClasico2);

        System.out.println(
                "Tipo: " +
                        usuarioClasico.getTipoUsuario() +
                        " | Límite tareas: " +
                        usuarioClasico.getLimiteTareasActivas()
        );

        System.out.println(
                "Tipo: " +
                        usuarioPremium.getTipoUsuario() +
                        " | Límite tareas: " +
                        (
                                usuarioPremium.getLimiteTareasActivas()
                                        == Integer.MAX_VALUE
                                        ? "Ilimitado"
                                        : usuarioPremium.getLimiteTareasActivas()
                        )
        );

        System.out.println(
                "Premium puede compartir con múltiples: " +
                        usuarioPremium.puedeCompartirConMultiplesUsuarios()
        );


// ============================================================
// AUTENTICACIÓN
// ============================================================
        System.out.println("\n--- Autenticación ---");

        System.out.println(
                "Autenticación juan123: " +
                        usuarioClasico.autenticar(
                                "juan123",
                                "pass123"
                        )
        );

        System.out.println(
                "Sesión activa: " +
                        usuarioClasico.sesionActiva()
        );


// ============================================================
// GESTORES
// ============================================================
        GestorTareas gestorTareas = new GestorTareas();

        GestorRecordatorios gestorRecordatorios =
                new GestorRecordatorios();


// ============================================================
// CREACIÓN DE TAREAS
// ============================================================
        System.out.println("\n--- Creación de Tareas ---");

        Tarea tarea1 = usuarioClasico.crearTarea(
                "Completar informe",
                "Terminar informe mensual de ventas",
                usuarioClasico.getNombreUsuario(),
                Prioridad.ALTA
        );

        Tarea tarea2 = usuarioClasico.crearTarea(
                "Revisar correos",
                "Revisar bandeja de entrada",
                usuarioClasico2.getNombreUsuario(),
                Prioridad.MEDIA
        );

        Tarea tarea3 = usuarioPremium.crearTarea(
                "Actualizar software",
                "Instalar últimas actualizaciones",
                usuarioPremium.getNombreUsuario(),
                Prioridad.BAJA
        );

        System.out.println(tarea1);
        System.out.println(tarea2);
        System.out.println(tarea3);


// ============================================================
// GUARDAR TAREAS
// ============================================================
        System.out.println("\n--- Guardado en GestorTareas ---");

        usuarioClasico.guardarTarea(gestorTareas, tarea1);
        usuarioClasico.guardarTarea(gestorTareas, tarea2);
        usuarioPremium.guardarTarea(gestorTareas, tarea3);

        System.out.println(
                "Tareas en el gestor: " +
                        gestorTareas.getTareas().size()
        );

        System.out.println(
                "Tareas de juan123: " +
                        usuarioClasico.getTareas().size()
        );

        System.out.println(
                "Tareas de maria_p: " +
                        usuarioPremium.getTareas().size()
        );


// ============================================================
// LISTADOS
// ============================================================
        System.out.println("\nListado desde el gestor:");

        for (Tarea tarea : gestorTareas.getTareas()) {

            System.out.println("  " + tarea);
        }

        System.out.println("\nListado de tareas de juan123:");

        for (Tarea tarea : usuarioClasico.getTareas()) {

            System.out.println("  " + tarea);
        }


// ============================================================
// CAMBIO DE ESTADO
// ============================================================
        System.out.println("\n--- Cambio de Estado ---");

        tarea1.cambiarEstado(Estado.EN_PROGRESO);

        System.out.println(
                "Tarea 1 después de cambiar a EN_PROGRESO: " +
                        tarea1.getEstado()
        );

        tarea1.cambiarEstado(Estado.COMPLETADA);

        System.out.println(
                "Tarea 1 después de cambiar a COMPLETADA: " +
                        tarea1.getEstado()
        );

        System.out.println(
                "¿Está completada?: " +
                        tarea1.esCompletada()
        );


// ============================================================
// COMPARTIR TAREAS
// ============================================================
        System.out.println("\n--- Compartir Tarea ---");

        tarea2.compartirConUsuario(
                usuarioPremium.getNombreUsuario()
        );

        tarea2.compartirConUsuario(
                usuarioClasico.getNombreUsuario()
        );

        System.out.println(
                "Tarea compartida con maria_p: " +
                        tarea2.estaCompartidaCon(
                                usuarioPremium.getNombreUsuario()
                        )
        );

        System.out.println(
                "Tarea compartida con pedro_l: " +
                        tarea2.estaCompartidaCon(
                                usuarioClasico2.getNombreUsuario()
                        )
        );

        System.out.println(
                "Cantidad de usuarios compartidos: " +
                        tarea2.getCantidadUsuariosCompartidos()
        );

        System.out.println(
                "Usuarios compartidos: " +
                        tarea2.getUsuariosCompartidos()
        );


// ============================================================
// RECORDATORIOS
// ============================================================
        System.out.println("\n--- Creación de Recordatorios ---");

        Recordatorio recordatorio1 =
                usuarioClasico.crearRecordatorio(
                        "Reunión equipo",
                        "Reunión semanal de seguimiento",
                        LocalDateTime.now().plusDays(1)
                );

        Recordatorio recordatorio2 =
                usuarioClasico.crearRecordatorio(
                        "Entrega IEEE",
                        "Entrega final del documento",
                        LocalDateTime.now().plusHours(2)
                );

        gestorRecordatorios.agregarRecordatorio(recordatorio1);
        gestorRecordatorios.agregarRecordatorio(recordatorio2);

        System.out.println(recordatorio1);
        System.out.println(recordatorio2);


// ============================================================
// STRATEGY PATTERN
// ============================================================
        System.out.println("\n--- Strategy Pattern ---");

        System.out.println("\nOrdenar por prioridad:");

        GestorOrdenamiento gestorPrioridad =
                new GestorOrdenamiento(
                        new OrdenarPorPrioridad()
                );

        mostrarTareas(
                gestorPrioridad.ordenar(
                        new ArrayList<>(gestorTareas.getTareas())
                )
        );

        System.out.println("\nOrdenar por estado:");

        GestorOrdenamiento gestorEstado =
                new GestorOrdenamiento(
                        new OrdenarPorEstado()
                );

        mostrarTareas(
                gestorEstado.ordenar(
                        new ArrayList<>(gestorTareas.getTareas())
                )
        );

        System.out.println("\nOrdenar por fecha:");

        GestorOrdenamiento gestorFecha =
                new GestorOrdenamiento(
                        new OrdenarPorFecha()
                );

        mostrarTareas(
                gestorFecha.ordenar(
                        new ArrayList<>(gestorTareas.getTareas())
                )
        );


// ============================================================
// THREADS
// ============================================================
        System.out.println("\n====================================================");
        System.out.println(" DEMOSTRACIÓN COMPLETA DE THREADS DEL PROYECTO ");
        System.out.println("====================================================\n");


// ============================================================
// THREAD → EJECUCIÓN DE TAREAS
// ============================================================
        System.out.println("\n============== THREAD: EJECUCIÓN DE TAREAS ==============\n");

        Tarea tareaThread1 = usuarioClasico.crearTarea(
                "Procesar facturas",
                "Procesar facturas del sistema",
                usuarioClasico.getNombreUsuario(),
                Prioridad.ALTA
        );

        Tarea tareaThread2 = usuarioPremium.crearTarea(
                "Respaldar base de datos",
                "Backup nocturno",
                usuarioPremium.getNombreUsuario(),
                Prioridad.MEDIA
        );

        Thread ejecucion1 = new Thread(
                new ProcesadorTareaRunnable(
                        tareaThread1,
                        1000
                ),
                "THREAD-EJECUCION-1"
        );

        Thread ejecucion2 = new Thread(
                new ProcesadorTareaRunnable(
                        tareaThread2,
                        1500
                ),
                "THREAD-EJECUCION-2"
        );

        ejecucion1.start();
        ejecucion2.start();


// ============================================================
// THREAD → NOTIFICACIONES
// ============================================================
        System.out.println("\n============== THREAD: NOTIFICACIONES ==============\n");

        Tarea tareaNotificacion = usuarioPremium.crearTarea(
                "Preparar presentación",
                "Presentación para gerencia",
                usuarioPremium.getNombreUsuario(),
                Prioridad.ALTA
        );

        tareaNotificacion.compartirConUsuario(usuarioClasico2.getNombreUsuario());
        tareaNotificacion.compartirConUsuario(usuarioClasico.getNombreUsuario());

        tareaNotificacion.cambiarEstado(Estado.EN_PROGRESO);

        Thread hiloNotificacion = new Thread(
                new NotificacionCambioEstado(
                        tareaNotificacion,
                        usuarioPremium
                ),
                "THREAD-NOTIFICACION"
        );

        hiloNotificacion.start();


// ============================================================
// THREAD → RECORDATORIOS
// ============================================================
        System.out.println("\n============== THREAD: RECORDATORIOS ==============\n");

        Thread hiloRecordatorios = new Thread(
                new VerificacionRecordatorios(
                        gestorRecordatorios.getRecordatorios(),
                        usuarioClasico,
                        60
                ),
                "THREAD-RECORDATORIOS"
        );

        hiloRecordatorios.start();


// ============================================================
// THREAD → ORDENAMIENTO
// ============================================================
        System.out.println("\n============== THREAD: ORDENAMIENTO ==============\n");

        GestorTareas gestorThread = new GestorTareas();

        Tarea orden1 = usuarioClasico.crearTarea(
                "Corregir errores",
                "Errores críticos",
                usuarioClasico2.getNombreUsuario(),
                Prioridad.ALTA
        );

        Tarea orden2 = usuarioClasico.crearTarea(
                "Actualizar documentación",
                "Manual técnico",
                usuarioClasico.getNombreUsuario(),
                Prioridad.BAJA
        );

        Tarea orden3 = usuarioPremium.crearTarea(
                "Desplegar servidor",
                "Deploy producción",
                usuarioPremium.getNombreUsuario(),
                Prioridad.MEDIA
        );

        orden2.cambiarEstado(Estado.EN_PROGRESO);

        usuarioClasico.guardarTarea(gestorThread, orden1);
        usuarioClasico.guardarTarea(gestorThread, orden2);
        usuarioPremium.guardarTarea(gestorThread, orden3);

        gestorThread.setEstrategia(
                new OrdenarPorPrioridad()
        );

        Thread hiloOrdenamiento = new Thread(
                new OrdenamientoAutomatico(
                        gestorThread,
                        "Ordenar por Prioridad"
                ),
                "THREAD-ORDENAMIENTO"
        );

        hiloOrdenamiento.start();


// ============================================================
// JOIN THREADS
// ============================================================
        try {

            ejecucion1.join();
            ejecucion2.join();

            hiloNotificacion.join();

            hiloRecordatorios.join();

            hiloOrdenamiento.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }


// ============================================================
// RESULTADOS
// ============================================================
        System.out.println("\n====================================================");
        System.out.println(" RESUMEN FINAL DE THREADS ");
        System.out.println("====================================================\n");

        System.out.println("ESTADOS FINALES DE TAREAS:\n");

        System.out.println(
                "- " +
                        tareaThread1.getTitulo() +
                        " → " +
                        tareaThread1.getEstado()
        );

        System.out.println(
                "- " +
                        tareaThread2.getTitulo() +
                        " → " +
                        tareaThread2.getEstado()
        );

        System.out.println(
                "- " +
                        tareaNotificacion.getTitulo() +
                        " → " +
                        tareaNotificacion.getEstado()
        );

        System.out.println("\nRECORDATORIOS:\n");

        for (Recordatorio r : gestorRecordatorios.getRecordatorios()) {

            System.out.println(
                    "- " +
                            r.getTitulo() +
                            " | Notificado: " +
                            r.isNotificado()
            );
        }


// ============================================================
// VALIDACIONES
// ============================================================
        System.out.println("\n--- Prueba de Validaciones ---");

        try {

            usuarioClasico.crearTarea(
                    "",
                    "Descripción",
                    usuarioClasico.getNombreUsuario(),
                    Prioridad.ALTA
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "✓ Validación título vacío: " +
                            e.getMessage()
            );
        }

        try {

            tarea1.compartirConUsuario(
                    usuarioClasico.getNombreUsuario()
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "✓ Validación compartir consigo mismo: " +
                            e.getMessage()
            );
        }

        try {

            tarea2.compartirConUsuario(
                    usuarioPremium.getNombreUsuario()
            );

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "✓ Validación compartir dos veces: " +
                            e.getMessage()
            );
        }

        try {

            tarea1.cambiarEstado(
                    Estado.CANCELADA
            );

        } catch (IllegalStateException e) {

            System.out.println(
                    "✓ Validación transición de estado: " +
                            e.getMessage()
            );
        }

        System.out.println(
                "guardarTarea(null) retorna: " +
                        usuarioClasico.guardarTarea(
                                gestorTareas,
                                null
                        )
        );

        System.out.println("\n=== PRUEBA COMPLETADA EXITOSAMENTE ===");
    }

    private static void mostrarTareas(List<Tarea> tareas) {

        for (Tarea tarea : tareas) {

            System.out.printf(
                    "  - [%-5s] [%-11s] %s%n",
                    tarea.getPrioridad().getNombre(),
                    tarea.getEstado().getNombre(),
                    tarea.getTitulo()
            );
        }
    }
}