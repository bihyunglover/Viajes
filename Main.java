import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        GestionUsuarios gestion = new GestionUsuarios();
        List<Viaje> listaViajes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Datos de prueba originales. Se registran sin imprimir mensajes.
        gestion.registrarUsuario(new Usuario("U001", "Ana Gómez",
                "555-1234", "ana@email.com"));
        listaViajes.add(new Viaje("V001", "U001", "Centro", "Norte",
                12.5, "Completado"));

        menuUsuarios(scanner, gestion, listaViajes);
        scanner.close();
    }

    // Recibe las estructuras compartidas para facilitar la integracion.
    public static void menuUsuarios(Scanner scanner, GestionUsuarios gestion,
            List<Viaje> listaViajes) {
        int opcion;
        do {
            System.out.println("\n--- MÓDULO 1: ADMINISTRACIÓN DE USUARIOS ---");
            System.out.println("1. Registrar nuevo usuario");
            System.out.println("2. Consultar datos de usuario");
            System.out.println("3. Modificar información de usuario");
            System.out.println("4. Consultar historial de viajes");
            System.out.println("5. Consultar cantidad total de viajes");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");

            if (!scanner.hasNextLine()) {
                return;
            }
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
                    System.out.println("Saliendo del Módulo 1...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 6);
    }

    // Captura datos y muestra el resultado del registro.
    private static void registrarUsuario(Scanner scanner, GestionUsuarios gestion) {
        System.out.print("ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Teléfono: ");
        String tel = scanner.nextLine().trim();
        System.out.print("Correo: ");
        String correo = scanner.nextLine().trim();

        if (id.isEmpty() || nombre.isEmpty() || tel.isEmpty() || correo.isEmpty()) {
            System.out.println("Error: Ningún campo puede estar vacío.");
            return;
        }
        Usuario nuevo = new Usuario(id, nombre, tel, correo);
        if (gestion.registrarUsuario(nuevo)) {
            System.out.println("Usuario registrado exitosamente.");
        } else {
            System.out.println("Error: Ya existe un usuario con el ID " + id);
        }
    }

    private static void consultarUsuario(Scanner scanner, GestionUsuarios gestion) {
        System.out.print("Ingrese ID del usuario a consultar: ");
        String id = scanner.nextLine().trim();
        Usuario usuario = gestion.consultarDatosUsuario(id);
        if (usuario != null) {
            System.out.println("--- DATOS DEL USUARIO ---");
            System.out.println(usuario);
        } else {
            System.out.println("Usuario no encontrado.");
        }
    }

    private static void modificarUsuario(Scanner scanner, GestionUsuarios gestion) {
        System.out.print("Ingrese ID del usuario a modificar: ");
        String id = scanner.nextLine().trim();
        if (gestion.buscarUsuarioPorId(id) == null) {
            System.out.println("No se pudo modificar: Usuario no encontrado.");
            return;
        }
        System.out.print("Nuevo nombre: ");
        String nombre = scanner.nextLine().trim();
        System.out.print("Nuevo teléfono: ");
        String tel = scanner.nextLine().trim();
        System.out.print("Nuevo correo: ");
        String correo = scanner.nextLine().trim();
        if (nombre.isEmpty() || tel.isEmpty() || correo.isEmpty()) {
            System.out.println("Error: Ningún campo puede estar vacío.");
            return;
        }
        if (gestion.modificarInformacion(id, nombre, tel, correo)) {
            System.out.println("Información del usuario actualizada correctamente.");
        } else {
            System.out.println("No se pudo modificar: Usuario no encontrado.");
        }
    }

    // Recibe la pila y la recorre mediante pop (LIFO).
    private static void mostrarHistorial(Scanner scanner, GestionUsuarios gestion,
            List<Viaje> listaViajes) {
        System.out.print("Ingrese ID del usuario: ");
        String id = scanner.nextLine().trim();
        Stack<Viaje> historial = gestion.consultarHistorialViajes(id, listaViajes);
        if (historial == null) {
            System.out.println("Este usuario no existe.");
        } else if (historial.isEmpty()) {
            System.out.println("El usuario no tiene viajes en su historial.");
        } else {
            System.out.println("--- HISTORIAL DE VIAJES (ID: " + id + ") ---");
            while (!historial.isEmpty()) {
                System.out.println(historial.pop());
            }
        }
    }

    private static void mostrarCantidadViajes(Scanner scanner, GestionUsuarios gestion,
            List<Viaje> listaViajes) {
        System.out.print("Ingrese ID del usuario: ");
        String id = scanner.nextLine().trim();
        int cantidad = gestion.consultarCantidadViajes(id, listaViajes);
        if (cantidad == -1) {
            System.out.println("Este usuario no existe.");
        } else {
            System.out.println("El usuario " + id + " tiene un total de "
                    + cantidad + " viaje(s) registrados.");
        }
    }
}
