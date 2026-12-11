import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        // Administradores de los módulos.
        GestionUsuarios gestion = new GestionUsuarios();
        GestionConductores gestionConductores = new GestionConductores();
        GestionMapa gestionMapa = new GestionMapa();

        // Administrador central de los viajes.
        GestionViajes gestionViajes = new GestionViajes(
                gestion,
                gestionConductores,
                gestionMapa
        );

        
        // USUARIOS

        gestion.registrarUsuario(new Usuario(
                "U1", "Giovanni", "6241234567",
                "cesar@correo.com"));

        gestion.registrarUsuario(new Usuario(
                "U2", "Dulce", "6242345678",
                "carlos@correo.com"));

        gestion.registrarUsuario(new Usuario(
                "U3", "Erandi", "6243456789",
                "ana@correo.com"));
        
        // CONDUCTORES

        gestionConductores.registrarConductor(
                "C1", "Christian Nohemy", "6244567890",
                "Nissan Versa", "ABC-123");

        gestionConductores.registrarConductor(
                "C2", "Maria Fernanda", "6245678901",
                "Toyota Corolla", "DEF-456");

        // Conectar conductores
        gestionConductores.conectarConductor("C1");
        gestionConductores.conectarConductor("C2");

        // Un único Scanner para todo el programa.
        try (Scanner scanner = new Scanner(System.in)) {

            int opcion;

            do {
                System.out.println("\n======================================");
                System.out.println("              VIAJESGO");
                System.out.println("======================================");
                System.out.println("1. Administración de usuarios");
                System.out.println("2. Administración de conductores");
                System.out.println("3. Administración del mapa");
                System.out.println("4. Historial de ViaJes");
                System.out.println("0. Salir del programa");

                opcion = leerEntero(scanner, "Selecciona un módulo: ");

                switch (opcion) {

                    case 1:
                        menuUsuarios(scanner, gestion, gestionViajes);
                        break;

                    case 2:
                        menuConductores(scanner, gestionConductores);
                        break;

                    case 3:
                        menuMapa(scanner, gestionMapa);
                        break;

                    case 4:
                        mostrarHistorial(scanner, gestion, gestionViajes.consultarViajes());
                        break;

                    case 0:
                        System.out.println("Gracias por utilizar ViajesGo.");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }

            } while (opcion != 0);
        }
    }

    // Lee textos y evita que los campos queden vacíos.
    private static String leerTexto(Scanner scanner, String mensaje) {

        String dato;

        do {
            System.out.print(mensaje);
            dato = scanner.nextLine().trim();

            if (dato.isEmpty()) {
                System.out.println("Error: Este campo es obligatorio.");
            }

        } while (dato.isEmpty());

        return dato;
    }

    // Lee números enteros y controla entradas incorrectas.
    private static int leerEntero(Scanner scanner, String mensaje) {

        while (true) {

            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();

            try {
                return Integer.parseInt(entrada);

            } catch (NumberFormatException e) {
                System.out.println("Error: Introduce un número entero válido.");
            }
        }
    }

    // =====================================================
    // MÓDULO 5: LECTURA DE DISTANCIAS DEL GRAFO
    // Permite distancias positivas o iguales a cero.
    // =====================================================

    private static double leerDistancia(
            Scanner scanner, String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String entrada = scanner.nextLine().trim()
                    .replace(',', '.');

            try {
                double distancia = Double.parseDouble(entrada);

                if (Double.isFinite(distancia) && distancia >= 0) {
                    return distancia;
                }

                System.out.println(
                        "Error: La distancia debe ser positiva o igual a cero.");

            } catch (NumberFormatException e) {

                System.out.println(
                        "Error: Introduce una distancia válida.");
            }
        }
    }

    // =====================================================
    //                  MÓDULO DE USUARIOS
    // =====================================================

    public static void menuUsuarios(
            Scanner scanner,
            GestionUsuarios gestion,
            GestionViajes gestionViajes) {

        int opcion;

        do {

            System.out.println("\n======================================");
            System.out.println("        ADMINISTRACIÓN DE USUARIOS");
            System.out.println("======================================");
            System.out.println("1. Registrar nuevo usuario");
            System.out.println("2. Consultar datos de usuario");
            System.out.println("3. Modificar información de usuario");
            System.out.println("4. Consultar historial de viajes");
            System.out.println("5. Consultar cantidad de viajes");
            System.out.println("6. Registrar solicitud de viaje");
            System.out.println("7. Volver al menú principal");

            opcion = leerEntero(scanner, "Selecciona una opción: ");

            switch (opcion) {

                case 1:
                    registrarUsuario(scanner, gestion);
                    break;

                case 2:
                    consultarUsuario(scanner, gestion);
                    break;

                case 3:
                    modificarUsuario(scanner, gestion);
                    break;

                case 4:
                    mostrarHistorial(
                            scanner, gestion,
                            gestionViajes.consultarViajes());
                    break;

                case 5:
                    mostrarCantidadViajes(
                            scanner, gestion,
                            gestionViajes.consultarViajes());
                    break;

                case 6:
                    registrarSolicitudViaje(
                            scanner, gestion, gestionViajes);
                    break;

                case 7:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 7);
    }

    // -----------------------------------------------------
    // 1. REGISTRAR USUARIO
    // -----------------------------------------------------

    private static void registrarUsuario(
            Scanner scanner,
            GestionUsuarios gestion) {

        System.out.println("\n===== REGISTRAR USUARIO =====");

        String id = leerTexto(scanner, "ID: ");
        String nombre = leerTexto(scanner, "Nombre completo: ");
        String telefono = leerTexto(scanner, "Teléfono: ");
        String correo = leerTexto(scanner, "Correo electrónico: ");

        Usuario nuevo = new Usuario(id, nombre, telefono, correo);

        boolean resultado = gestion.registrarUsuario(nuevo);

        if (resultado) {
            System.out.println("Usuario registrado exitosamente.");
        } else {
            System.out.println("Error: Ya existe un usuario con ese ID.");
        }
    }

    // -----------------------------------------------------
    // 2. CONSULTAR USUARIO
    // -----------------------------------------------------

    private static void consultarUsuario(
            Scanner scanner,
            GestionUsuarios gestion) {

        System.out.println("\n===== CONSULTAR USUARIO =====");

        String id = leerTexto(scanner, "Ingrese ID del usuario: ");

        Usuario usuario = gestion.consultarDatosUsuario(id);

        if (usuario != null) {
            System.out.println("\n===== DATOS DEL USUARIO =====");
            System.out.println(usuario);
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    // -----------------------------------------------------
    // 3. MODIFICAR USUARIO
    // -----------------------------------------------------

    private static void modificarUsuario(
            Scanner scanner,
            GestionUsuarios gestion) {

        System.out.println("\n===== MODIFICAR USUARIO =====");

        String id = leerTexto(scanner, "Ingrese ID del usuario: ");

        Usuario usuario = gestion.buscarUsuarioPorId(id);

        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.println("Ingrese los nuevos datos:");

        String nombre = leerTexto(scanner, "Nuevo nombre: ");
        String telefono = leerTexto(scanner, "Nuevo teléfono: ");
        String correo = leerTexto(scanner, "Nuevo correo: ");

        boolean resultado = gestion.modificarInformacion(
                id, nombre, telefono, correo
        );

        if (resultado) {
            System.out.println("Información actualizada correctamente.");
        } else {
            System.out.println("No se pudo modificar el usuario.");
        }
    }

    // -----------------------------------------------------
    // 4. CONSULTAR HISTORIAL DE VIAJES
    // esta al final, las dos usan las mismas funciones.
    // -----------------------------------------------------

    // -----------------------------------------------------
    // 5. CONSULTAR CANTIDAD DE VIAJES
    // -----------------------------------------------------

    private static void mostrarCantidadViajes(
            Scanner scanner,
            GestionUsuarios gestion,
            List<Viaje> listaViajes) {

        System.out.println("\n===== CANTIDAD DE VIAJES =====");

        String id = leerTexto(scanner, "Ingrese ID del usuario: ");

        int cantidad =
                gestion.consultarCantidadViajes(id, listaViajes);

        if (cantidad == -1) {
            System.out.println("Este usuario no existe.");
        } else {
            System.out.println("El usuario " + id
                    + " tiene " + cantidad
                    + " viaje(s) registrado(s).");
        }
    }

    // =====================================================
    // MÓDULO 4 Y MÓDULO 5: REGISTRO DE SOLICITUD DE VIAJE
    // =====================================================

    private static void registrarSolicitudViaje(
            Scanner scanner,
            GestionUsuarios gestion,
            GestionViajes gestionViajes) {

        System.out.println("\n===== SOLICITAR VIAJE =====");

        String idUsuario = leerTexto(
                scanner, "ID del usuario: ");

        String origen = leerTexto(
                scanner, "ID de la ubicación de origen: ");

        String destino = leerTexto(
                scanner, "ID de la ubicación de destino: ");

        // La gestión central valida los datos, calcula la ruta
        // mediante Dijkstra y asigna un conductor disponible.
        ResultadoSolicitud resultado =
                gestionViajes.solicitarViaje(
                        idUsuario, origen, destino);

        System.out.println("\n" + resultado.getMensaje());

        if (resultado.isExitoso()) {
            System.out.println(resultado.getViaje());
        }
    }

    // =====================================================
    //                MÓDULO DE CONDUCTORES
    // =====================================================

    public static void menuConductores(
            Scanner scanner,
            GestionConductores gestionConductores) {

        int opcion;

        do {

            System.out.println("\n======================================");
            System.out.println("         CENTRO DE CONDUCTORES");
            System.out.println("======================================");
            System.out.println("1. Registrar nuevo conductor");
            System.out.println("2. Ver conductores registrados");
            System.out.println("3. Buscar conductor");
            System.out.println("4. Conectarse a la plataforma");
            System.out.println("5. Desconectarse de la plataforma");
            System.out.println("6. Ver conductores disponibles");
            System.out.println("7. Asignar próximo viaje");
            System.out.println("8. Finalizar viaje en curso");
            System.out.println("9. Ver historial de viajes");
            System.out.println("0. Volver al menú principal");

            opcion = leerEntero(scanner, "Selecciona una opción: ");

            switch (opcion) {

                case 1:
                    registrarConductor(scanner, gestionConductores);
                    break;

                case 2:
                    mostrarConductores(gestionConductores);
                    break;

                case 3:
                    mostrarConductorPorID(scanner, gestionConductores);
                    break;

                case 4:
                    conectarConductor(scanner, gestionConductores);
                    break;

                case 5:
                    desconectarConductor(scanner, gestionConductores);
                    break;

                case 6:
                    mostrarConductoresDisponibles(gestionConductores);
                    break;

                case 7:
                    asignarConductor(gestionConductores);
                    break;

                case 8:
                    finalizarViaje(scanner, gestionConductores);
                    break;

                case 9:
                    mostrarHistorialConductor(scanner, gestionConductores);
                    break;

                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    // -----------------------------------------------------
    // 1. REGISTRAR CONDUCTOR
    // -----------------------------------------------------

    private static void registrarConductor(
            Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== REGISTRAR CONDUCTOR =====");

        String id = leerTexto(scanner, "ID del conductor: ");
        String nombre = leerTexto(scanner, "Nombre completo: ");
        String telefono = leerTexto(scanner, "Teléfono: ");
        String vehiculo = leerTexto(scanner, "Vehículo: ");
        String placas = leerTexto(scanner, "Placas: ");

        String resultado = gestionConductores.registrarConductor(
                id, nombre, telefono, vehiculo, placas
        );

        System.out.println(resultado);
    }

    // -----------------------------------------------------
    // 2. MOSTRAR CONDUCTORES
    // -----------------------------------------------------

    private static void mostrarConductores(
            GestionConductores gestionConductores) {

        System.out.println("\n===== CONDUCTORES REGISTRADOS =====");

        List<Conductor> conductores =
                gestionConductores.consultarConductores();

        if (conductores.isEmpty()) {
            System.out.println("No hay conductores registrados.");
            return;
        }

        for (Conductor conductor : conductores) {
            mostrarInformacionConductor(conductor);
        }
    }

    // -----------------------------------------------------
    // 3. BUSCAR CONDUCTOR
    // -----------------------------------------------------

    private static void mostrarConductorPorID(
            Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== BUSCAR CONDUCTOR =====");

        String id = leerTexto(scanner, "Ingrese ID del conductor: ");

        Conductor conductor =
                gestionConductores.buscarConductor(id);

        if (conductor != null) {
            mostrarInformacionConductor(conductor);
        } else {
            System.out.println("Conductor no encontrado.");
        }
    }

    // -----------------------------------------------------
    // 4. CONECTAR CONDUCTOR
    // -----------------------------------------------------

    private static void conectarConductor(
            Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== CONECTAR CONDUCTOR =====");

        String id = leerTexto(scanner, "Ingrese ID del conductor: ");

        String resultado = gestionConductores.conectarConductor(id);

        System.out.println(resultado);
    }

    // -----------------------------------------------------
    // 5. DESCONECTAR CONDUCTOR
    // -----------------------------------------------------

    private static void desconectarConductor(
            Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== DESCONECTAR CONDUCTOR =====");

        String id = leerTexto(scanner, "Ingrese ID del conductor: ");

        String resultado = gestionConductores.desconectarConductor(id);

        System.out.println(resultado);
    }

    // -----------------------------------------------------
    // 6. CONSULTAR CONDUCTORES DISPONIBLES
    // -----------------------------------------------------

    private static void mostrarConductoresDisponibles(
            GestionConductores gestionConductores) {

        System.out.println("\n===== CONDUCTORES DISPONIBLES =====");

        List<Conductor> disponibles =
                gestionConductores.consultarDisponibles();

        if (disponibles.isEmpty()) {
            System.out.println("No hay conductores disponibles.");
            return;
        }

        for (Conductor conductor : disponibles) {
            mostrarInformacionConductor(conductor);
        }
    }

    // -----------------------------------------------------
    // 7. ASIGNAR CONDUCTOR
    // -----------------------------------------------------

    private static void asignarConductor(
            GestionConductores gestionConductores) {

        System.out.println("\n===== ASIGNAR CONDUCTOR =====");

        Conductor conductor =
                gestionConductores.asignarConductor();

        if (conductor == null) {
            System.out.println("No hay conductores disponibles.");
            return;
        }

        System.out.println("¡Conductor asignado correctamente!");
        mostrarInformacionConductor(conductor);
    }

    // -----------------------------------------------------
    // 8. FINALIZAR VIAJE
    // -----------------------------------------------------

    private static void finalizarViaje(
            Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== FINALIZAR VIAJE =====");

        String id = leerTexto(scanner, "ID del conductor: ");

        String descripcion = leerTexto(
                scanner, "Descripción del viaje realizado: "
        );

        String resultado =
                gestionConductores.finalizarViaje(id, descripcion);

        System.out.println(resultado);
    }

    // -----------------------------------------------------
    // 9. HISTORIAL DEL CONDUCTOR
    // -----------------------------------------------------

    private static void mostrarHistorialConductor(
            Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== HISTORIAL DE VIAJES =====");

        String id = leerTexto(scanner, "Ingrese ID del conductor: ");

        List<String> historial =
                gestionConductores.consultarHistorial(id);

        if (historial == null) {
            System.out.println("El conductor no existe.");
            return;
        }

        if (historial.isEmpty()) {
            System.out.println("Este conductor no tiene viajes registrados.");
            return;
        }

        System.out.println("\n--- HISTORIAL DEL CONDUCTOR ---");

        for (int i = 0; i < historial.size(); i++) {
            System.out.println((i + 1) + ". " + historial.get(i));
        }

        System.out.println("Total de viajes: " + historial.size());
    }

    // =====================================================
    // MÉTODO AUXILIAR PARA MOSTRAR CONDUCTORES
    // =====================================================

    private static void mostrarInformacionConductor(
            Conductor conductor) {

        System.out.println("--------------------------------------");
        System.out.println("ID: " + conductor.getId());
        System.out.println("Nombre: " + conductor.getNombre());
        System.out.println("Teléfono: " + conductor.getTelefono());
        System.out.println("Vehículo: " + conductor.getVehiculo());
        System.out.println("Placas: " + conductor.getPlacas());
        System.out.println("Estado: " + conductor.getEstado());
        System.out.println("--------------------------------------");
    }

    // =====================================================
    //                  MÓDULO DEL MAPA
    // =====================================================

    public static void menuMapa(
            Scanner scanner,
            GestionMapa gestionMapa) {

        int opcion;

        do {

            System.out.println("\n======================================");
            System.out.println("         ADMINISTRACIÓN DEL MAPA");
            System.out.println("======================================");
            System.out.println("1. Registrar ubicación");
            System.out.println("2. Registrar conexión entre ubicaciones");
            System.out.println("3. Ver ubicaciones registradas");
            System.out.println("4. Ver conexiones registradas");
            System.out.println("0. Volver al menú principal");

            opcion = leerEntero(scanner, "Selecciona una opción: ");

            switch (opcion) {

                case 1:
                    registrarUbicacion(scanner, gestionMapa);
                    break;

                case 2:
                    registrarConexion(scanner, gestionMapa);
                    break;

                case 3:
                    mostrarUbicaciones(gestionMapa);
                    break;

                case 4:
                    mostrarConexiones(gestionMapa);
                    break;

                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);
    }

    private static void registrarUbicacion(
            Scanner scanner,
            GestionMapa gestionMapa) {

        System.out.println("\n===== REGISTRAR UBICACIÓN =====");

        String id = leerTexto(scanner, "ID de la ubicación: ");
        String nombre = leerTexto(scanner, "Nombre de la ubicación: ");

        String resultado = gestionMapa.registrarUbicacion(id, nombre);

        System.out.println(resultado);
    }

    private static void registrarConexion(
            Scanner scanner,
            GestionMapa gestionMapa) {

        System.out.println("\n===== REGISTRAR CONEXIÓN =====");

        String origen = leerTexto(scanner, "ID de la ubicación A: ");
        String destino = leerTexto(scanner, "ID de la ubicación B: ");

        double distancia = leerDistancia(
                scanner, "Distancia en kilómetros: ");

        String resultado = gestionMapa.registrarConexion(
                origen, destino, distancia);

        System.out.println(resultado);
    }


        private static void mostrarUbicaciones(GestionMapa gestionMapa) {

            System.out.println("\n===== UBICACIONES REGISTRADAS =====");

            Map<String, String> ubicaciones =
                    gestionMapa.obtenerUbicaciones();

            if (ubicaciones.isEmpty()) {
                System.out.println("No hay ubicaciones registradas.");
                return;
            }

            for (Map.Entry<String, String> ubicacion
                    : ubicaciones.entrySet()) {

                System.out.println(
                        "ID: " + ubicacion.getKey()
                        + " | Nombre: " + ubicacion.getValue()
                );
            }
        }

    private static void mostrarConexiones(GestionMapa gestionMapa) {

        System.out.println("\n===== CONEXIONES REGISTRADAS =====");

        List<String> conexiones = gestionMapa.consultarConexiones();

        if (conexiones.isEmpty()) {
            System.out.println("No hay conexiones registradas.");
            return;
        }

        for (String conexion : conexiones) {
            System.out.println(conexion);
        }
    }

    // -----------------------------------------------------
    // Modulo 6 CONSULTAR HISTORIAL DE VIAJES
    // Reutiliza GestionUsuarios.consultarHistorialViajes y Viaje.toString()
    // -----------------------------------------------------

    private static void mostrarHistorial(
            Scanner scanner,
            GestionUsuarios gestion,
            List<Viaje> listaViajes) {

        System.out.println("\n===== HISTORIAL DE VIAJES =====");

        String id = leerTexto(scanner, "Ingrese ID del usuario: ");

        Stack<Viaje> historial =
                gestion.consultarHistorialViajes(id, listaViajes);

        imprimirHistorialViajes(
                id,
                historial,
                "Este usuario no existe.",
                "El usuario no tiene viajes registrados."
        );
    }

    // Método único para imprimir pilas de Viaje sin repetir código.
    private static void imprimirHistorialViajes(
            String id,
            Stack<Viaje> historial,
            String mensajeNoExiste,
            String mensajeVacio) {

        if (historial == null) {
            System.out.println(mensajeNoExiste);
            return;
        }

        if (historial.isEmpty()) {
            System.out.println(mensajeVacio);
            return;
        }

        System.out.println("\n--- HISTORIAL DEL USUARIO " + id + " ---");

        while (!historial.isEmpty()) {
            System.out.println(historial.pop());
        }
    }
}
