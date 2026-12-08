
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        // Crear los administradores de cada módulo.
        GestionUsuarios gestion = new GestionUsuarios();
        GestionConductores gestionConductores = new GestionConductores();
        GestionMapa gestionMapa = new GestionMapa();

        // Lista general donde se almacenan las solicitudes de viaje.
        List<Viaje> listaViajes = new ArrayList<>();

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
                System.out.println("0. Salir del programa");

                opcion = leerEntero(scanner, "Selecciona un módulo: ");

                switch (opcion) {

                    case 1:
                        menuUsuarios(scanner, gestion, listaViajes);
                        break;

                    case 2:
                        menuConductores(scanner, gestionConductores);
                        break;

                    case 3:
                        menuMapa(scanner, gestionMapa);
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

    // =====================================================
    // MÉTODOS GENERALES DE ENTRADA
    // =====================================================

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

    // Lee números decimales y acepta punto o coma decimal.
    private static double leerDecimal(Scanner scanner, String mensaje) {

        while (true) {

            System.out.print(mensaje);

            String entrada = scanner.nextLine().trim()
                    .replace(',', '.');

            try {
                double numero = Double.parseDouble(entrada);

                if (Double.isFinite(numero) && numero > 0) {
                    return numero;
                }

                System.out.println("La cantidad debe ser mayor que cero.");

            } catch (NumberFormatException e) {
                System.out.println("Error: Introduce una cantidad válida.");
            }
        }
    }

    // =====================================================
    //                  MÓDULO DE USUARIOS
    // =====================================================

    public static void menuUsuarios(
            Scanner scanner,
            GestionUsuarios gestion,
            List<Viaje> listaViajes) {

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
            System.out.println("6. Volver al menú principal");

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
                    mostrarHistorial(scanner, gestion, listaViajes);
                    break;

                case 5:
                    mostrarCantidadViajes(scanner, gestion, listaViajes);
                    break;

                case 6:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 6);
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
    // -----------------------------------------------------

    private static void mostrarHistorial(
            Scanner scanner,
            GestionUsuarios gestion,
            List<Viaje> listaViajes) {

        System.out.println("\n===== HISTORIAL DE VIAJES =====");

        String id = leerTexto(scanner, "Ingrese ID del usuario: ");

        Stack<Viaje> historial =
                gestion.consultarHistorialViajes(id, listaViajes);

        if (historial == null) {

            System.out.println("Este usuario no existe.");

        } else if (historial.isEmpty()) {

            System.out.println("El usuario no tiene viajes registrados.");

        } else {

            System.out.println("\n--- HISTORIAL DEL USUARIO " + id + " ---");

            while (!historial.isEmpty()) {
                System.out.println(historial.pop());
            }
        }
    }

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
    // MÓDULO DEL MAPA
    // =====================================================

    public static void menuMapa(Scanner scanner, GestionMapa gestionMapa) {
        int opcion;
        do {
            System.out.println("\n======================================");
            System.out.println("        ADMINISTRACIÓN DEL MAPA");
            System.out.println("======================================");
            System.out.println("1. Mostrar todas las ubicaciones");
            System.out.println("2. Registrar nueva ubicación");
            System.out.println("3. Registrar conexión entre ubicaciones");
            System.out.println("4. Consultar conexiones de una ubicación");
            System.out.println("5. Mostrar el mapa en modo texto");
            System.out.println("6. Calcular ruta más corta");
            System.out.println("0. Volver al menú principal");
            opcion = leerEntero(scanner, "Selecciona una opción: ");

            switch (opcion) {
                case 1:
                    mostrarUbicaciones(gestionMapa);
                    break;
                case 2:
                    registrarUbicacion(scanner, gestionMapa);
                    break;
                case 3:
                    registrarConexion(scanner, gestionMapa);
                    break;
                case 4:
                    consultarConexiones(scanner, gestionMapa);
                    break;
                case 5:
                    mostrarMapa(gestionMapa);
                    break;
                case 6:
                    calcularRuta(scanner, gestionMapa);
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
    // 1. MOSTRAR UBICACIONES
    // -----------------------------------------------------
    private static void mostrarUbicaciones(GestionMapa gestionMapa) {
        System.out.println("\n===== UBICACIONES =====");
        Map<String, String> ubicaciones = gestionMapa.obtenerUbicaciones();

        if (ubicaciones.isEmpty()) {
            System.out.println("No hay ubicaciones registradas.");
            return;
        }
        for (Map.Entry<String, String> u : ubicaciones.entrySet()) {
            System.out.println(u.getKey() + ". " + u.getValue());
        }
    }

    // -----------------------------------------------------
    // 2. REGISTRAR UBICACIÓN
    // -----------------------------------------------------
    private static void registrarUbicacion(Scanner scanner, GestionMapa gestionMapa) {
        System.out.println("\n===== REGISTRAR UBICACIÓN =====");
        String id = leerTexto(scanner, "ID de la ubicación (ej. H): ");
        String nombre = leerTexto(scanner, "Nombre de la ubicación: ");

        System.out.println(gestionMapa.registrarUbicacion(id, nombre));
    }

    // -----------------------------------------------------
    // 3. REGISTRAR CONEXIÓN
    // -----------------------------------------------------
    private static void registrarConexion(Scanner scanner, GestionMapa gestionMapa) {
        System.out.println("\n===== REGISTRAR CONEXIÓN =====");
        mostrarUbicaciones(gestionMapa);

        String origen = leerTexto(scanner, "ID de la ubicación de origen: ");
        String destino = leerTexto(scanner, "ID de la ubicación de destino: ");
        double distancia = leerDecimal(scanner, "Distancia en kilómetros: ");

        System.out.println(gestionMapa.registrarConexion(origen, destino, distancia));
    }

    // -----------------------------------------------------
    // 4. CONSULTAR CONEXIONES DE UNA UBICACIÓN
    // -----------------------------------------------------
    private static void consultarConexiones(Scanner scanner, GestionMapa gestionMapa) {
        System.out.println("\n===== CONEXIONES DE UNA UBICACIÓN =====");
        String id = leerTexto(scanner, "ID de la ubicación: ");

        Map<String, Double> conexiones = gestionMapa.obtenerConexiones(id);

        if (conexiones == null) {
            System.out.println("La ubicación no existe.");
            return;
        }
        if (conexiones.isEmpty()) {
            System.out.println("Esta ubicación no tiene conexiones.");
            return;
        }

        System.out.println("\nConexiones de " + gestionMapa.obtenerNombre(id) + ":");
        for (Map.Entry<String, Double> c : conexiones.entrySet()) {
            System.out.println("  -> " + gestionMapa.obtenerNombre(c.getKey())
                    + " (" + c.getKey() + "): " + c.getValue() + " km");
        }
    }

    // -----------------------------------------------------
    // 5. MOSTRAR EL MAPA EN MODO TEXTO
    // -----------------------------------------------------
    private static void mostrarMapa(GestionMapa gestionMapa) {
        System.out.println("\n===== MAPA DE LA CIUDAD =====");
        Map<String, String> ubicaciones = gestionMapa.obtenerUbicaciones();

        if (ubicaciones.isEmpty()) {
            System.out.println("El mapa está vacío.");
            return;
        }

        // Para cada ubicación se imprimen sus conexiones.
        for (Map.Entry<String, String> u : ubicaciones.entrySet()) {
            System.out.println(u.getValue() + " (" + u.getKey() + ")");
            Map<String, Double> conexiones = gestionMapa.obtenerConexiones(u.getKey());

            if (conexiones.isEmpty()) {
                System.out.println("   (sin conexiones)");
            }
            for (Map.Entry<String, Double> c : conexiones.entrySet()) {
                System.out.println("   -> " + gestionMapa.obtenerNombre(c.getKey())
                        + " (" + c.getKey() + "): " + c.getValue() + " km");
            }
        }
    }

    // -----------------------------------------------------
    // 6. CALCULAR RUTA MÁS CORTA
    // -----------------------------------------------------
    private static void calcularRuta(Scanner scanner, GestionMapa gestionMapa) {
        System.out.println("\n===== CALCULAR RUTA MÁS CORTA =====");
        mostrarUbicaciones(gestionMapa);

        String origen = leerTexto(scanner, "ID de origen: ");
        String destino = leerTexto(scanner, "ID de destino: ");

        if (!gestionMapa.existeUbicacion(origen) || !gestionMapa.existeUbicacion(destino)) {
            System.out.println("Alguna de las ubicaciones no existe.");
            return;
        }
        if (origen.equalsIgnoreCase(destino)) {
            System.out.println("El origen y el destino deben ser diferentes.");
            return;
        }

        Ruta ruta = gestionMapa.calcularRutaMasCorta(origen, destino);

        if (ruta == null) {
            System.out.println("No hay una ruta disponible entre esas ubicaciones.");
            return;
        }

        // Se convierten los IDs de la ruta a nombres para mostrarlos.
        StringBuilder texto = new StringBuilder();
        for (String id : ruta.getUbicaciones()) {
            if (texto.length() > 0) {
                texto.append(" -> ");
            }
            texto.append(gestionMapa.obtenerNombre(id));
        }
        System.out.println("\nRuta encontrada:");
        System.out.println(texto);
        System.out.println("Distancia total: " + ruta.getDistanciaTotal() + " km");
    }

    // =====================================================
    // MÓDULO DE SOLICITUDES DE VIAJE
    // =====================================================

    public static void menuViajes(
            Scanner scanner,
            GestionViajes gestionViajes,
            GestionMapa gestionMapa) {

        int opcion;
        do {
            System.out.println("\n======================================");
            System.out.println("       GESTIÓN DE SOLICITUDES DE VIAJE");
            System.out.println("======================================");
            System.out.println("1. Solicitar un viaje");
            System.out.println("2. Iniciar viaje (conductor)");
            System.out.println("3. Completar viaje (conductor)");
            System.out.println("4. Cancelar viaje");
            System.out.println("5. Consultar viajes");
            System.out.println("0. Volver al menú principal");
            opcion = leerEntero(scanner, "Selecciona una opción: ");

            switch (opcion) {
                case 1:
                    solicitarViaje(scanner, gestionViajes, gestionMapa);
                    break;
                case 2:
                    iniciarViaje(scanner, gestionViajes);
                    break;
                case 3:
                    completarViaje(scanner, gestionViajes);
                    break;
                case 4:
                    cancelarViaje(scanner, gestionViajes);
                    break;
                case 5:
                    consultarViajes(gestionViajes);
                    break;
                case 0:
                    System.out.println("Volviendo al menú principal...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // 1. SOLICITAR VIAJE
    private static void solicitarViaje(
            Scanner scanner,
            GestionViajes gestionViajes,
            GestionMapa gestionMapa) {

        System.out.println("\n======================================");
        System.out.println("            SOLICITAR VIAJE");
        System.out.println("======================================");

        String idUsuario = leerTexto(scanner, "Ingrese ID del usuario: ");

        System.out.println("\nSeleccione ubicación de origen y destino:");
        mostrarUbicaciones(gestionMapa);

        String origen = leerTexto(scanner, "Origen (ID): ");
        String destino = leerTexto(scanner, "Destino (ID): ");

        System.out.println("\nBuscando conductor disponible y calculando ruta óptima...");
        ResultadoSolicitud resultado =
                gestionViajes.solicitarViaje(idUsuario, origen, destino);

        // Si falló alguna validación, se muestra el motivo.
        if (!resultado.isExitoso()) {
            System.out.println("No se pudo solicitar el viaje: " + resultado.getMensaje());
            return;
        }

        Viaje viaje = resultado.getViaje();
        Conductor conductor = viaje.getConductor();

        System.out.println("\nConductor asignado:");
        System.out.println("ID: " + conductor.getId());
        System.out.println("Nombre: " + conductor.getNombre());
        System.out.println("Vehículo: " + conductor.getVehiculo());
        System.out.println("Placas: " + conductor.getPlacas());

        System.out.println("\nRuta encontrada:");
        System.out.println(viaje.getRutaTexto());
        System.out.println("Distancia total: " + viaje.getDistancia() + " km");

        System.out.println("\n======================================");
        System.out.println("            VIAJE REGISTRADO");
        System.out.println("======================================");
        System.out.println("ID del viaje: " + viaje.getIdViaje());
        System.out.println("Usuario: " + viaje.getIdUsuario());
        System.out.println("Conductor: " + conductor.getId());
        System.out.println("Estado: " + viaje.getEstado().toUpperCase());
        System.out.println("======================================");
    }

    // 2. INICIAR VIAJE
    private static void iniciarViaje(Scanner scanner, GestionViajes gestionViajes) {
        System.out.println("\n===== INICIAR VIAJE =====");
        String idViaje = leerTexto(scanner, "ID del viaje: ");
        System.out.println(gestionViajes.iniciarViaje(idViaje));
    }

    // 3. COMPLETAR VIAJE
    private static void completarViaje(Scanner scanner, GestionViajes gestionViajes) {
        System.out.println("\n===== COMPLETAR VIAJE =====");
        String idViaje = leerTexto(scanner, "ID del viaje: ");
        System.out.println(gestionViajes.completarViaje(idViaje));
    }

    // 4. CANCELAR VIAJE
    private static void cancelarViaje(Scanner scanner, GestionViajes gestionViajes) {
        System.out.println("\n===== CANCELAR VIAJE =====");
        String idViaje = leerTexto(scanner, "ID del viaje: ");
        System.out.println(gestionViajes.cancelarViaje(idViaje));
    }

    // 5. CONSULTAR VIAJES
    private static void consultarViajes(GestionViajes gestionViajes) {
        System.out.println("\n===== VIAJES REGISTRADOS =====");
        List<Viaje> viajes = gestionViajes.consultarViajes();

        if (viajes.isEmpty()) {
            System.out.println("No hay viajes registrados.");
            return;
        }
        for (Viaje viaje : viajes) {
            System.out.println(viaje);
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
}
