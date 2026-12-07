
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class GestionConductores {

    private ArrayList<Conductor> conductores;
    private Queue<Conductor> colaConductores;
    private Scanner scanner;

    public GestionConductores(Scanner scanner) {

        this.scanner = scanner;
        conductores = new ArrayList<>();
        colaConductores = new LinkedList<>();
    }

    // Buscar conductor por su identificador
    public Conductor buscarConductor(String id) {

        for (Conductor conductor : conductores) {

            if (conductor.getId().equalsIgnoreCase(id)) {
                return conductor;
            }
        }

        return null;
    }

    // Registrar un conductor
    public void registrarConductor() {

        System.out.println("\n===== REGISTRAR CONDUCTOR =====");

        System.out.print("Ingrese ID del conductor: ");
        String id = scanner.nextLine().trim();

        if (id.isEmpty()) {
            System.out.println("El ID es obligatorio.");
            return;
        }

        if (buscarConductor(id) != null) {
            System.out.println("Error: El ID ya se encuentra registrado.");
            return;
        }

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine().trim();

        System.out.print("Telefono: ");
        String telefono = scanner.nextLine().trim();

        System.out.print("Vehiculo: ");
        String vehiculo = scanner.nextLine().trim();

        System.out.print("Placas: ");
        String placas = scanner.nextLine().trim();

        if (nombre.isEmpty() || telefono.isEmpty()
                || vehiculo.isEmpty() || placas.isEmpty()) {

            System.out.println("Error: Todos los campos son obligatorios.");
            return;
        }

        Conductor nuevo = new Conductor(
                id, nombre, telefono, vehiculo, placas
        );

        conductores.add(nuevo);

        System.out.println("¡Conductor registrado con éxito en ViajesGo!");
    }

    // Consultar todos los conductores registrados
    public void consultarConductores() {

        System.out.println("\n===== LISTA DE CONDUCTORES =====");

        if (conductores.isEmpty()) {
            System.out.println("No hay conductores registrados.");
            return;
        }

        for (Conductor conductor : conductores) {
            conductor.mostrarInformacion();
        }
    }

    // Buscar y mostrar un conductor
    public void buscarPorID() {

        System.out.println("\n===== BUSCAR CONDUCTOR =====");

        System.out.print("Ingrese el ID del conductor: ");
        String id = scanner.nextLine().trim();

        Conductor conductor = buscarConductor(id);

        if (conductor != null) {
            conductor.mostrarInformacion();
        } else {
            System.out.println("No se encontro el conductor.");
        }
    }

    // Conectar un conductor y agregarlo a la cola FIFO
    public void conectarConductor() {

        System.out.println("\n===== CONECTAR CONDUCTOR =====");

        System.out.print("Ingrese el ID del conductor: ");
        String id = scanner.nextLine().trim();

        Conductor conductor = buscarConductor(id);

        if (conductor == null) {
            System.out.println("El conductor no existe.");
            return;
        }

        if (!conductor.getEstado().equals("Desconectado")) {
            System.out.println("El conductor no puede conectarse.");
            System.out.println("Estado actual: " + conductor.getEstado());
            return;
        }

        conductor.setEstado("Disponible");
        colaConductores.offer(conductor);

        System.out.println("¡Ahora estás conectado a ViajesGo!");
        System.out.println("Se agrego al final de la cola FIFO.");
    }

    // Desconectar un conductor
    public void desconectarConductor() {

        System.out.println("\n===== DESCONECTAR CONDUCTOR =====");

        System.out.print("Ingrese el ID del conductor: ");
        String id = scanner.nextLine().trim();

        Conductor conductor = buscarConductor(id);

        if (conductor == null) {
            System.out.println("El conductor no existe.");
            return;
        }

        if (conductor.getEstado().equals("Ocupado")) {
            System.out.println("No se puede desconectar mientras realiza un viaje.");
            return;
        }

        if (conductor.getEstado().equals("Desconectado")) {
            System.out.println("El conductor ya esta desconectado.");
            return;
        }

        colaConductores.remove(conductor);
        conductor.setEstado("Desconectado");

        System.out.println("Has finalizado tu conexión con la plataforma.");
    }

    // Consultar conductores disponibles
    public void consultarDisponibles() {

        System.out.println("\n===== CONDUCTORES DISPONIBLES =====");

        if (colaConductores.isEmpty()) {
            System.out.println("En este momento no hay conductores disponibles.");
            return;
        }

        for (Conductor conductor : colaConductores) {
            conductor.mostrarInformacion();
        }
    }

    // Asignar conductor siguiendo FIFO
    public void asignarConductor() {

        System.out.println("\n===== ASIGNAR CONDUCTOR =====");

        if (colaConductores.isEmpty()) {
            System.out.println("No hay conductores disponibles.");
            return;
        }

        Conductor conductor = colaConductores.poll();

        conductor.setEstado("Ocupado");

        System.out.println("¡Se ha asignado un conductor al viaje!");
        System.out.println("ID: " + conductor.getId());
        System.out.println("Nombre: " + conductor.getNombre());
        System.out.println("Vehiculo: " + conductor.getVehiculo());
        System.out.println("Placas: " + conductor.getPlacas());
        System.out.println("Estado: " + conductor.getEstado());
    }

    // Finalizar viaje y reincorporar al conductor al final de la cola
    public void finalizarViaje() {

        System.out.println("\n===== FINALIZAR VIAJE =====");

        System.out.print("Ingrese el ID del conductor: ");
        String id = scanner.nextLine().trim();

        Conductor conductor = buscarConductor(id);

        if (conductor == null) {
            System.out.println("El conductor no existe.");
            return;
        }

        if (!conductor.getEstado().equals("Ocupado")) {
            System.out.println("El conductor no tiene un viaje en curso.");
            return;
        }

        System.out.print("Descripcion del viaje realizado: ");
        String viaje = scanner.nextLine().trim();

        if (viaje.isEmpty()) {
            System.out.println("La descripcion del viaje es obligatoria.");
            return;
        }

        conductor.getHistorialViajes().add(viaje);

        conductor.setEstado("Disponible");
        colaConductores.offer(conductor);

        System.out.println("¡El viaje ha finalizado con éxito!");
        //El conductor regreso al final de la cola FIFO
        System.out.println("Se ha registrado el viaje en el historial del conductor.");
        System.out.println("El conductor ha sido reincorporado al final de la cola FIFO.");
    }

    // Consultar historial de viajes de un conductor
    public void consultarHistorial() {

        System.out.println("\n===== HISTORIAL DE VIAJES =====");

        System.out.print("Ingrese el ID del conductor: ");
        String id = scanner.nextLine().trim();

        Conductor conductor = buscarConductor(id);

        if (conductor == null) {
            System.out.println("El conductor no existe.");
            return;
        }

        System.out.println("\nConductor: " + conductor.getNombre());
        System.out.println("ID: " + conductor.getId());

        ArrayList<String> historial = conductor.getHistorialViajes();

        if (historial.isEmpty()) {

            System.out.println("Este conductor no tiene viajes registrados.");

        } else {

            for (int i = 0; i < historial.size(); i++) {
                System.out.println((i + 1) + ". " + historial.get(i));
            }

            System.out.println("Total de viajes: " + historial.size());
        }
    }

    // Menu del modulo de conductores
    public void menu() {

        int opcion = -1;

        do {

            System.out.println("\n======================================");
            System.out.println("              VIAJESGO");
            System.out.println("         CENTRO DE CONDUCTORES");
            System.out.println("======================================");
            System.out.println("   Gestiona tu actividad en la plataforma");
            System.out.println("--------------------------------------");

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

          System.out.print("\n¿Qué operación deseas realizar? ");

            try {

                opcion = Integer.parseInt(scanner.nextLine());

                switch (opcion) {

                    case 1:
                        registrarConductor();
                        break;

                    case 2:
                        consultarConductores();
                        break;

                    case 3:
                        buscarPorID();
                        break;

                    case 4:
                        conectarConductor();
                        break;

                    case 5:
                        desconectarConductor();
                        break;

                    case 6:
                        consultarDisponibles();
                        break;

                    case 7:
                        asignarConductor();
                        break;

                    case 8:
                        finalizarViaje();
                        break;

                    case 9:
                        consultarHistorial();
                        break;

                    case 0:
                        System.out.println("Volviendo al inicio de ViajesGo...");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } catch (NumberFormatException e) {

                opcion = -1;
                System.out.println("Error: Ingrese una opcion numerica.");
            }

        } while (opcion != 0);
    }
}
