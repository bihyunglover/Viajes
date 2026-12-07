
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class Main {

    public static void main(String[] args) {

        /*
         * CREACIÓN DE OBJETOS Y ESTRUCTURAS
         *
         * Se crean las clases encargadas de administrar los módulos
         * de usuarios y conductores.
         *
         * Main funciona como intermediario entre el usuario
         * y las clases de gestión.
         */

        GestionUsuarios gestion = new GestionUsuarios();

        GestionConductores gestionConductores =
                new GestionConductores();

        // Lista general donde se almacenan los viajes.
        List<Viaje> listaViajes = new ArrayList<>();

        // Scanner único para recibir los datos desde consola.
        Scanner scanner = new Scanner(System.in);


        /*
         * DATOS DE PRUEBA
         *
         * Se registra un usuario y un viaje de ejemplo
         * para comprobar el funcionamiento del módulo.
         */
        gestion.registrarUsuario(
                new Usuario("U001", "Ana Gómez",
                        "555-1234", "ana@email.com")
        );

                // Registro de conductor de prueba.
        String resultadoConductor = gestionConductores.registrarConductor(
                "C001",                 // ID del conductor
                "Christian Ruiz",       // Nombre completo
                "6241234567",           // Teléfono
                "Nissan Versa 2022",    // Vehículo
                "BCS-123-A"              // Placas
        );

        // Main muestra el resultado del registro.
        System.out.println(resultadoConductor);

        listaViajes.add(
                new Viaje("V001", "U001", "Centro",
                        "Norte", 12.5, "Completado")
        );
//es el menú principal que permite al usuario elegir entre el módulo de usuarios o conductores
        int opcion;

        do {

            System.out.println("\n======================================");
            System.out.println("              VIAJESGO");
            System.out.println("======================================");
            System.out.println("1. Administración de usuarios");
            System.out.println("2. Administración de conductores");
            System.out.println("0. Salir del programa");
            System.out.print("Selecciona un módulo: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {

                case 1:
                    menuUsuarios(scanner, gestion, listaViajes);
                    break;

                case 2:
                    menuConductores(scanner, gestionConductores);
                    break;

                case 0:
                    System.out.println("Gracias por utilizar ViajesGo.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 0);

        // Cerrar Scanner al finalizar el programa.
        scanner.close();
    }

    /*
     * Controla las operaciones del módulo de usuarios.
     * Recibe las dependencias necesarias desde el método main.
     */
    public static void menuUsuarios(Scanner scanner,
            GestionUsuarios gestion, List<Viaje> listaViajes) {

        int opcion;

        do {

            System.out.println("\n===== ADMINISTRACIÓN DE USUARIOS =====");
            System.out.println("1. Registrar nuevo usuario");
            System.out.println("2. Consultar datos de usuario");
            System.out.println("3. Modificar información de usuario");
            System.out.println("4. Consultar historial de viajes");
            System.out.println("5. Consultar cantidad total de viajes");
            System.out.println("6. Volver al menú principal");
            System.out.print("Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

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



    // 1. REGISTRAR USUARIO

    /*
     * Main solicita los datos y crea el objeto Usuario.
     * GestionUsuarios recibe el objeto, valida el ID y lo registra.
     * Devuelve true o false según el resultado.
     */
    private static void registrarUsuario(Scanner scanner,
            GestionUsuarios gestion) {

        System.out.println("\n===== REGISTRAR USUARIO =====");

        System.out.print("ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Correo: ");
        String correo = scanner.nextLine().trim();

        // Validar que los campos no estén vacíos.
        if (id.isEmpty() || nombre.isEmpty()
                || telefono.isEmpty() || correo.isEmpty()) {

            System.out.println("Error: Todos los campos son obligatorios.");
            return;
        }

        // Crear el objeto con los datos recibidos.
        Usuario nuevo = new Usuario(id, nombre, telefono, correo);

        // Enviar el objeto a la clase de gestión.
        boolean resultado = gestion.registrarUsuario(nuevo);

        // Main muestra el resultado.
        if (resultado) {
            System.out.println("Usuario registrado exitosamente.");
        } else {
            System.out.println("Error: Ya existe un usuario con ese ID.");
        }
    }


    // 2. CONSULTAR DATOS DEL USUARIO

    /*
     * Solicita el ID y recibe el objeto Usuario.
     * La clase de gestión solamente devuelve los datos.
     */
    private static void consultarUsuario(Scanner scanner,
            GestionUsuarios gestion) {

        System.out.println("\n===== CONSULTAR USUARIO =====");

        System.out.print("Ingrese ID del usuario: ");
        String id = scanner.nextLine().trim();

        Usuario usuario = gestion.consultarDatosUsuario(id);

        if (usuario != null) {
            System.out.println("--- DATOS DEL USUARIO ---");
            System.out.println(usuario);
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }


    // 3. MODIFICAR INFORMACIÓN DEL USUARIO

    /*
     * Main solicita los nuevos datos.
     * GestionUsuarios realiza la modificación y devuelve un boolean.
     */
    private static void modificarUsuario(Scanner scanner,
            GestionUsuarios gestion) {

        System.out.println("\n===== MODIFICAR USUARIO =====");

        System.out.print("Ingrese ID del usuario: ");
        String id = scanner.nextLine().trim();

        // Comprobar que el usuario exista antes de solicitar cambios.
        if (gestion.buscarUsuarioPorId(id) == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }

        System.out.print("Nuevo nombre: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Nuevo teléfono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Nuevo correo: ");
        String correo = scanner.nextLine().trim();

        if (nombre.isEmpty() || telefono.isEmpty() || correo.isEmpty()) {
            System.out.println("Error: Todos los campos son obligatorios.");
            return;
        }

        // Enviar los nuevos datos para realizar la modificación.
        boolean resultado = gestion.modificarInformacion(
                id, nombre, telefono, correo
        );

        if (resultado) {
            System.out.println("Información actualizada correctamente.");
        } else {
            System.out.println("No se pudo modificar el usuario.");
        }
    }


    // 4. CONSULTAR HISTORIAL DE VIAJES

    /*
     * GestionUsuarios recibe el ID y la lista de viajes,
     * filtra los registros y devuelve una pila Stack<Viaje>.
     *
     * Main comprueba el resultado y muestra los viajes.
     */
    private static void mostrarHistorial(Scanner scanner,
            GestionUsuarios gestion, List<Viaje> listaViajes) {

        System.out.println("\n===== HISTORIAL DE VIAJES =====");

        System.out.print("Ingrese ID del usuario: ");
        String id = scanner.nextLine().trim();

        // Recibir la pila devuelta por GestionUsuarios.
        Stack<Viaje> historial =
                gestion.consultarHistorialViajes(id, listaViajes);

        // Si devuelve null, el usuario no existe.
        if (historial == null) {

            System.out.println("Este usuario no existe.");

        } else if (historial.isEmpty()) {

            // Si está vacía, el usuario no tiene viajes.
            System.out.println("El usuario no tiene viajes en su historial.");

        } else {

            System.out.println("--- HISTORIAL DE VIAJES (ID: " + id + ") ---");

            /*
             * pop() obtiene y elimina el elemento superior de la pila.
             * De esta manera se muestran los viajes en orden LIFO.
             */
            while (!historial.isEmpty()) {
                System.out.println(historial.pop());
            }
        }
    }


    // 5. CONSULTAR CANTIDAD DE VIAJES

    /*
     * GestionUsuarios cuenta los viajes y devuelve un número entero.
     * Devuelve -1 cuando el usuario no existe.
     */
    private static void mostrarCantidadViajes(Scanner scanner,
            GestionUsuarios gestion, List<Viaje> listaViajes) {

        System.out.println("\n===== CANTIDAD DE VIAJES =====");

        System.out.print("Ingrese ID del usuario: ");
        String id = scanner.nextLine().trim();

        // Recibir la cantidad calculada por GestionUsuarios.
        int cantidad =
                gestion.consultarCantidadViajes(id, listaViajes);

        if (cantidad == -1) {
            System.out.println("Este usuario no existe.");
        } else {
            System.out.println("El usuario " + id
                    + " ha realizado un total de "
                    + cantidad + " viaje(s).");
        }
    }


    // =========================================================
    //                  MÓDULO DE CONDUCTORES
    // =========================================================

    /*
     * Menú encargado de controlar todas las operaciones
     * correspondientes al registro y administración de conductores.
     *
     * Los datos se solicitan desde Main y se envían a GestionConductores.
     */
    public static void menuConductores(Scanner scanner,
            GestionConductores gestionConductores) {

        int opcion;

        do {

            System.out.println("\n======================================");
            System.out.println("              VIAJESGO");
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
            System.out.print("Selecciona una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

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


    // 1. REGISTRAR CONDUCTOR

    /*
     * Main solicita los datos y los envía como parámetros.
     * GestionConductores valida y registra al conductor.
     * Devuelve un mensaje que Main imprime.
     */
    private static void registrarConductor(Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== REGISTRAR CONDUCTOR =====");

        System.out.print("ID del conductor: ");
        String id = scanner.nextLine().trim();

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Teléfono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Vehículo: ");
        String vehiculo = scanner.nextLine().trim();

        System.out.print("Placas: ");
        String placas = scanner.nextLine().trim();

        String resultado = gestionConductores.registrarConductor(
                id, nombre, telefono, vehiculo, placas
        );

        System.out.println(resultado);
    }


    // 2. CONSULTAR CONDUCTORES REGISTRADOS

    /*
     * Recibe la lista de conductores desde GestionConductores
     * y Main se encarga de mostrar cada registro.
     */
    private static void mostrarConductores(
            GestionConductores gestionConductores) {

        System.out.println("\n===== CONDUCTORES REGISTRADOS =====");

        ArrayList<Conductor> conductores =
                gestionConductores.consultarConductores();

        if (conductores.isEmpty()) {
            System.out.println("No hay conductores registrados.");
            return;
        }

        for (Conductor conductor : conductores) {
            mostrarInformacionConductor(conductor);
        }
    }


    // 3. BUSCAR CONDUCTOR POR ID

    private static void mostrarConductorPorID(Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== BUSCAR CONDUCTOR =====");

        System.out.print("Ingrese ID del conductor: ");
        String id = scanner.nextLine().trim();

        Conductor conductor =
                gestionConductores.buscarConductor(id);

        if (conductor != null) {
            mostrarInformacionConductor(conductor);
        } else {
            System.out.println("No se encontró el conductor.");
        }
    }


    // 4. CONECTAR CONDUCTOR

    /*
     * GestionConductores valida el estado y lo agrega a la cola FIFO
     * cuando puede conectarse.
     */
    private static void conectarConductor(Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== CONECTAR CONDUCTOR =====");

        System.out.print("Ingrese ID del conductor: ");
        String id = scanner.nextLine().trim();

        String resultado =
                gestionConductores.conectarConductor(id);

        System.out.println(resultado);
    }


    // 5. DESCONECTAR CONDUCTOR

    private static void desconectarConductor(Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== DESCONECTAR CONDUCTOR =====");

        System.out.print("Ingrese ID del conductor: ");
        String id = scanner.nextLine().trim();

        String resultado =
                gestionConductores.desconectarConductor(id);

        System.out.println(resultado);
    }


    // 6. CONSULTAR CONDUCTORES DISPONIBLES

    private static void mostrarConductoresDisponibles(
            GestionConductores gestionConductores) {

        System.out.println("\n===== CONDUCTORES DISPONIBLES =====");

        ArrayList<Conductor> disponibles =
                gestionConductores.consultarDisponibles();

        if (disponibles.isEmpty()) {
            System.out.println("No hay conductores disponibles.");
            return;
        }

        for (Conductor conductor : disponibles) {
            mostrarInformacionConductor(conductor);
        }
    }


    // 7. ASIGNAR CONDUCTOR

    /*
     * GestionConductores obtiene al primer conductor de la cola FIFO.
     * Devuelve el objeto asignado o null si no hay disponibles.
     */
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


    // 8. FINALIZAR VIAJE

    /*
     * Main solicita el ID y la descripción del viaje.
     * GestionConductores registra el viaje en el historial
     * y reincorpora al conductor a la cola FIFO.
     */
    private static void finalizarViaje(Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== FINALIZAR VIAJE =====");

        System.out.print("ID del conductor: ");
        String id = scanner.nextLine().trim();

        System.out.print("Descripción del viaje realizado: ");
        String viaje = scanner.nextLine().trim();

        String resultado =
                gestionConductores.finalizarViaje(id, viaje);

        System.out.println(resultado);
    }


    // 9. CONSULTAR HISTORIAL DEL CONDUCTOR

    private static void mostrarHistorialConductor(Scanner scanner,
            GestionConductores gestionConductores) {

        System.out.println("\n===== HISTORIAL DE VIAJES =====");

        System.out.print("Ingrese ID del conductor: ");
        String id = scanner.nextLine().trim();

        ArrayList<String> historial =
                gestionConductores.consultarHistorial(id);

        if (historial == null) {
            System.out.println("El conductor no existe.");
            return;
        }

        if (historial.isEmpty()) {
            System.out.println("Este conductor no tiene viajes registrados.");
            return;
        }

        System.out.println("--- HISTORIAL DEL CONDUCTOR ---");

        for (int i = 0; i < historial.size(); i++) {
            System.out.println((i + 1) + ". " + historial.get(i));
        }

        System.out.println("Total de viajes: " + historial.size());
    }


    // MÉTODO AUXILIAR PARA MOSTRAR LOS DATOS DEL CONDUCTOR

    /*
     * Centraliza la impresión de los datos de un conductor.
     * Se reutiliza en las consultas y asignaciones para evitar
     * repetir las mismas instrucciones.
     */
    private static void mostrarInformacionConductor(Conductor conductor) {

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
