package org.example.ui;

import org.example.catalog.Estado;
import org.example.catalog.Prioridad;
import org.example.models.Recordatorio;
import org.example.models.Tarea;
import org.example.models.Usuario;
import org.example.patterns.factory.usuario.UsuarioClasicoFactory;
import org.example.patterns.factory.usuario.UsuarioFactory;
import org.example.patterns.factory.usuario.UsuarioPremiumFactory;
import org.example.patterns.strategy.ordenamiento.GestorOrdenamiento;
import org.example.patterns.strategy.ordenamiento.OrdenarPorEstado;
import org.example.patterns.strategy.ordenamiento.OrdenarPorFecha;
import org.example.patterns.strategy.ordenamiento.OrdenarPorPrioridad;
import org.example.services.GestorRecordatorios;
import org.example.services.GestorTareas;
import org.example.threads.NotificacionCambioEstado;
import org.example.threads.OrdenamientoAutomatico;
import org.example.threads.ProcesadorTareaRunnable;
import org.example.threads.VerificacionRecordatorios;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EntradaDatos {

    private static final Scanner scanner =
            new Scanner(System.in);

    public static void iniciar() {

        System.out.println("=======================================");
        System.out.println(" SISTEMA DE GESTIÓN DE TAREAS ");
        System.out.println("=======================================\n");

        UsuarioFactory clasicoFactory =
                new UsuarioClasicoFactory();

        UsuarioFactory premiumFactory =
                new UsuarioPremiumFactory();

        GestorTareas gestorTareas =
                new GestorTareas();

        GestorRecordatorios gestorRecordatorios =
                new GestorRecordatorios();

        Usuario usuario = crearUsuario(
                clasicoFactory,
                premiumFactory
        );

        boolean salir = false;

        while (!salir) {

            mostrarMenu();

            int opcion =
                    Integer.parseInt(scanner.nextLine());

            switch (opcion) {

                case 1 ->
                        crearTarea(
                                usuario,
                                gestorTareas
                        );

                case 2 ->
                        crearRecordatorio(
                                usuario,
                                gestorRecordatorios
                        );

                case 3 ->
                        mostrarTareas(
                                gestorTareas
                        );

                case 4 ->
                        mostrarRecordatorios(
                                gestorRecordatorios
                        );

                case 5 ->
                        ordenarTareas(
                                gestorTareas
                        );

                case 6 ->
                        cambiarEstado(
                                gestorTareas
                        );

                case 7 ->
                        ejecutarThreadTarea(
                                gestorTareas
                        );

                case 8 ->
                        ejecutarThreadRecordatorio(
                                gestorRecordatorios,
                                usuario
                        );

                case 9 ->
                        ejecutarThreadOrdenamiento(
                                gestorTareas
                        );

                case 10 -> {

                    salir = true;

                    System.out.println(
                            "\nSaliendo del sistema..."
                    );
                }

                default ->
                        System.out.println(
                                "Opción inválida."
                        );
            }
        }
    }

    // ============================================================
    // CREAR USUARIO
    // ============================================================

    private static Usuario crearUsuario(
            UsuarioFactory clasicoFactory,
            UsuarioFactory premiumFactory
    ) {

        System.out.println("Seleccione tipo usuario:");
        System.out.println("1. Clásico");
        System.out.println("2. Premium");

        int opcion =
                Integer.parseInt(scanner.nextLine());

        System.out.print("Usuario: ");
        String username = scanner.nextLine();

        System.out.print("Contraseña: ");
        String password = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        if (opcion == 1) {

            return clasicoFactory.crearUsuario(
                    username,
                    password,
                    email,
                    nombre
            );
        }

        return premiumFactory.crearUsuario(
                username,
                password,
                email,
                nombre
        );
    }

    // ============================================================
    // MENÚ
    // ============================================================

    private static void mostrarMenu() {

        System.out.println("\n=======================================");
        System.out.println(" MENÚ PRINCIPAL ");
        System.out.println("=======================================");

        System.out.println("1. Crear tarea");
        System.out.println("2. Crear recordatorio");
        System.out.println("3. Mostrar tareas");
        System.out.println("4. Mostrar recordatorios");
        System.out.println("5. Ordenar tareas");
        System.out.println("6. Cambiar estado tarea");
        System.out.println("7. Ejecutar thread tarea");
        System.out.println("8. Ejecutar thread recordatorios");
        System.out.println("9. Ejecutar thread ordenamiento");
        System.out.println("10. Salir");

        System.out.print("\nSeleccione opción: ");
    }

    // ============================================================
    // CREAR TAREA
    // ============================================================

    private static void crearTarea(
            Usuario usuario,
            GestorTareas gestor
    ) {

        try {

            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            System.out.print("Descripción: ");
            String descripcion = scanner.nextLine();

            System.out.println("Prioridad:");
            System.out.println("1. BAJA");
            System.out.println("2. MEDIA");
            System.out.println("3. ALTA");

            int opcion =
                    Integer.parseInt(scanner.nextLine());

            Prioridad prioridad = switch (opcion) {

                case 1 -> Prioridad.BAJA;
                case 2 -> Prioridad.MEDIA;
                default -> Prioridad.ALTA;
            };

            Tarea tarea = usuario.crearTarea(
                    titulo,
                    descripcion,
                    usuario.getNombreUsuario(),
                    prioridad
            );

            usuario.guardarTarea(
                    gestor,
                    tarea
            );

            System.out.println(
                    "\nTarea creada correctamente."
            );

            System.out.println(tarea);

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // ============================================================
    // CREAR RECORDATORIO
    // ============================================================

    private static void crearRecordatorio(
            Usuario usuario,
            GestorRecordatorios gestor
    ) {

        try {

            System.out.print("Título: ");
            String titulo = scanner.nextLine();

            System.out.print("Descripción: ");
            String descripcion = scanner.nextLine();

            Recordatorio recordatorio =
                    usuario.crearRecordatorio(
                            titulo,
                            descripcion,
                            LocalDateTime.now().plusHours(1)
                    );

            gestor.agregarRecordatorio(
                    recordatorio
            );

            System.out.println(
                    "\nRecordatorio creado."
            );

            System.out.println(recordatorio);

        } catch (Exception e) {

            System.out.println(
                    "Error: " + e.getMessage()
            );
        }
    }

    // ============================================================
    // MOSTRAR TAREAS
    // ============================================================

    private static void mostrarTareas(
            GestorTareas gestor
    ) {

        System.out.println("\n=== TAREAS ===");

        if (gestor.getTareas().isEmpty()) {

            System.out.println(
                    "No existen tareas."
            );

            return;
        }

        for (Tarea tarea : gestor.getTareas()) {

            System.out.println(tarea);
        }
    }

    // ============================================================
    // MOSTRAR RECORDATORIOS
    // ============================================================

    private static void mostrarRecordatorios(
            GestorRecordatorios gestor
    ) {

        System.out.println(
                "\n=== RECORDATORIOS ==="
        );

        if (gestor.getRecordatorios().isEmpty()) {

            System.out.println(
                    "No existen recordatorios."
            );

            return;
        }

        for (
                Recordatorio recordatorio
                : gestor.getRecordatorios()
        ) {

            System.out.println(recordatorio);
        }
    }

    // ============================================================
    // ORDENAR TAREAS
    // ============================================================

    private static void ordenarTareas(
            GestorTareas gestor
    ) {

        if (gestor.getTareas().isEmpty()) {

            System.out.println(
                    "No hay tareas."
            );

            return;
        }

        System.out.println("\nOrdenar por:");
        System.out.println("1. Prioridad");
        System.out.println("2. Estado");
        System.out.println("3. Fecha");

        int opcion =
                Integer.parseInt(scanner.nextLine());

        GestorOrdenamiento gestorOrdenamiento;

        switch (opcion) {

            case 1 ->
                    gestorOrdenamiento =
                            new GestorOrdenamiento(
                                    new OrdenarPorPrioridad()
                            );

            case 2 ->
                    gestorOrdenamiento =
                            new GestorOrdenamiento(
                                    new OrdenarPorEstado()
                            );

            default ->
                    gestorOrdenamiento =
                            new GestorOrdenamiento(
                                    new OrdenarPorFecha()
                            );
        }

        List<Tarea> tareasOrdenadas =
                gestorOrdenamiento.ordenar(
                        new ArrayList<>(
                                gestor.getTareas()
                        )
                );

        System.out.println(
                "\n=== TAREAS ORDENADAS ==="
        );

        for (Tarea tarea : tareasOrdenadas) {

            System.out.println(tarea);
        }
    }

    // ============================================================
    // CAMBIAR ESTADO
    // ============================================================

    private static void cambiarEstado(
            GestorTareas gestor
    ) {

        if (gestor.getTareas().isEmpty()) {

            System.out.println(
                    "No hay tareas."
            );

            return;
        }

        for (
                int i = 0;
                i < gestor.getTareas().size();
                i++
        ) {

            System.out.println(
                    (i + 1) +
                            ". " +
                            gestor.getTareas()
                                    .get(i)
                                    .getTitulo()
            );
        }

        System.out.print(
                "Seleccione tarea: "
        );

        int indice =
                Integer.parseInt(scanner.nextLine()) - 1;

        Tarea tarea =
                gestor.getTareas().get(indice);

        System.out.println("1. PENDIENTE");
        System.out.println("2. EN_PROGRESO");
        System.out.println("3. COMPLETADA");

        int opcion =
                Integer.parseInt(scanner.nextLine());

        Estado estado = switch (opcion) {

            case 1 -> Estado.PENDIENTE;
            case 2 -> Estado.EN_PROGRESO;
            default -> Estado.COMPLETADA;
        };

        tarea.cambiarEstado(estado);

        System.out.println(
                "Estado actualizado."
        );
    }

    // ============================================================
    // THREAD TAREA
    // ============================================================

    private static void ejecutarThreadTarea(
            GestorTareas gestor
    ) {

        if (gestor.getTareas().isEmpty()) {

            System.out.println(
                    "No hay tareas."
            );

            return;
        }

        for (
                int i = 0;
                i < gestor.getTareas().size();
                i++
        ) {

            System.out.println(
                    (i + 1) +
                            ". " +
                            gestor.getTareas()
                                    .get(i)
                                    .getTitulo()
            );
        }

        System.out.print(
                "Seleccione tarea: "
        );

        int indice =
                Integer.parseInt(scanner.nextLine()) - 1;

        Tarea tarea =
                gestor.getTareas().get(indice);

        Thread hilo = new Thread(
                new ProcesadorTareaRunnable(
                        tarea,
                        1000
                )
        );

        hilo.start();

        try {

            hilo.join();

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }

    // ============================================================
    // THREAD RECORDATORIOS
    // ============================================================

    private static void ejecutarThreadRecordatorio(
            GestorRecordatorios gestor,
            Usuario usuario
    ) {

        Thread hilo = new Thread(
                new VerificacionRecordatorios(
                        gestor.getRecordatorios(),
                        usuario,
                        60
                )
        );

        hilo.start();
    }

    // ============================================================
    // THREAD ORDENAMIENTO
    // ============================================================

    private static void ejecutarThreadOrdenamiento(
            GestorTareas gestor
    ) {

        gestor.setEstrategia(
                new OrdenarPorPrioridad()
        );

        Thread hilo = new Thread(
                new OrdenamientoAutomatico(
                        gestor,
                        "Ordenamiento automático"
                )
        );

        hilo.start();
    }
}