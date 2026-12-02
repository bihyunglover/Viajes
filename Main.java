import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GestionUsuarios gestion = new GestionUsuarios();
        List<Viaje> listaViajes = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Datos de prueba iniciales
        gestion.registrarUsuario(new Usuario("U001", "Ana Gómez", "555-1234", "ana@email.com"));
        listaViajes.add(new Viaje("V001", "U001", "Centro", "Norte", 12.5, "Completado"));

        int opcion = 0;
        do {
            System.out.println("\n--- MÓDULO 1: ADMINISTRACIÓN DE USUARIOS ---");
            System.out.println("1. Registrar nuevo usuario");
            System.out.println("2. Consultar datos de usuario");
            System.out.println("3. Modificar información de usuario");
            System.out.println("4. Consultar historial de viajes");
            System.out.println("5. Consultar cantidad total de viajes");
            System.out.println("6. Salir");
            System.out.print("Selecciona una opción: ");

            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    System.out.print("ID: ");
                    String id = scanner.nextLine();
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Teléfono: ");
                    String tel = scanner.nextLine();
                    System.out.print("Correo: ");
                    String correo = scanner.nextLine();
                    gestion.registrarUsuario(new Usuario(id, nombre, tel, correo));
                    break;
                case 2:
                    System.out.print("Ingrese ID del usuario a consultar: ");
                    id = scanner.nextLine();
                    Usuario u = gestion.consultarDatosUsuario(id);
                    if (u != null) {
                        System.out.println("--- DATOS DEL USUARIO ---");
                        System.out.println(u);
                    } else {
                        System.out.println("Usuario no encontrado.");
                    }
                    break;
                case 3:
                    System.out.print("Ingrese ID del usuario a modificar: ");
                    id = scanner.nextLine();
                    System.out.print("Nuevo Nombre: ");
                    nombre = scanner.nextLine();
                    System.out.print("Nuevo Teléfono: ");
                    tel = scanner.nextLine();
                    System.out.print("Nuevo Correo: ");
                    correo = scanner.nextLine();
                    gestion.modificarInformacion(id, nombre, tel, correo);
                    break;
                case 4:
                    System.out.print("Ingrese ID del usuario: ");
                    id = scanner.nextLine();
                    gestion.consultarHistorialViajes(id, listaViajes);
                    break;
                case 5:
                    System.out.print("Ingrese ID del usuario: ");
                    id = scanner.nextLine();
                    gestion.consultarCantidadViajes(id, listaViajes);
                    break;
                case 6:
                    System.out.println("Saliendo del Módulo 1...");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 6);

        scanner.close();
    }
}
