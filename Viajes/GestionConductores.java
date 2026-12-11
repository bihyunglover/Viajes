
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GestionConductores {

    /*
     * Lista que almacena todos los conductores registrados
     * en la plataforma ViajesGo.
     */
    private ArrayList<Conductor> conductores;

   //cola fifo que almacena los conductores disponibles para asignar viajes.
    private Queue<Conductor> colaConductores;


    /*
     * Constructor:
     * Inicializa la lista de conductores y la cola de disponibilidad.
     *
     * CAMBIO IMPORTANTE:
     * Ya no recibe Scanner como parámetro porque esta clase
     * no debe solicitar datos directamente al usuario.
     */
    public GestionConductores() {
        conductores = new ArrayList<>();
        colaConductores = new LinkedList<>();
    }


    //busca al conductor por su ID, ignorando mayúsculas y minúsculas. Devuelve el objeto Conductor si lo encuentra, o null si no existe.
    public Conductor buscarConductor(String id) {

        for (Conductor conductor : conductores) {

            // Compara los ID sin distinguir entre mayúsculas y minúsculas.
            if (conductor.getId().equalsIgnoreCase(id)) {
                return conductor;
            }
        }

        return null;
    }



    public String registrarConductor(String id, String nombre,
            String telefono, String vehiculo, String placas) {

        // Validar que el ID no esté vacío.
        if (id == null || id.trim().isEmpty()) {
            return "El ID es obligatorio.";
        }

        // Evitar que se registren dos conductores con el mismo ID.
        if (buscarConductor(id) != null) {
            return "Error: El ID ya se encuentra registrado.";
        }

        // Comprobar que todos los campos tengan información.
        if (nombre == null || nombre.trim().isEmpty()
                || telefono == null || telefono.trim().isEmpty()
                || vehiculo == null || vehiculo.trim().isEmpty()
                || placas == null || placas.trim().isEmpty()) {

            return "Error: Todos los campos son obligatorios.";
        }

        // Crear el objeto con los datos recibidos.
        Conductor nuevo = new Conductor(id, nombre, telefono, vehiculo, placas);

        // Guardar el nuevo conductor en la lista general.
        conductores.add(nuevo);

        return "¡Conductor registrado con éxito en ViajesGo!";
    }


    /*
     * Devuelve la lista de conductores registrados.
     *
     * Se crea una copia de la lista para evitar que otras clases
     * modifiquen directamente la lista interna de esta clase.
     */
    public ArrayList<Conductor> consultarConductores() {
        return new ArrayList<>(conductores);
    }


    //si cumple las condiciones para conectarse, lo agrega al final de la cola FIFO de conductores disponibles.
    public String conectarConductor(String id) {

        Conductor conductor = buscarConductor(id);

        // Verificar que el conductor esté registrado.
        if (conductor == null) {
            return "El conductor no existe.";
        }

        // Evitar conectar a alguien que ya está disponible u ocupado.
        if (!conductor.getEstado().equals("Desconectado")) {
            return "El conductor no puede conectarse. Estado actual: "
                    + conductor.getEstado();
        }

        // Actualizar su estado.
        conductor.setEstado("Disponible");

        // Agregarlo al final de la cola de conductores disponibles.
        colaConductores.offer(conductor);

        return "Conductor conectado y agregado al final de la cola FIFO.";
    }


    //permite desconectar a un conductor, siempre que no esté ocupado realizando un viaje.
    public String desconectarConductor(String id) {

        Conductor conductor = buscarConductor(id);

        if (conductor == null) {
            return "El conductor no existe.";
        }

        // Un conductor ocupado no puede desconectarse.
        if (conductor.getEstado().equals("Ocupado")) {
            return "No se puede desconectar mientras realiza un viaje.";
        }

        // Comprobar si ya estaba desconectado.
        if (conductor.getEstado().equals("Desconectado")) {
            return "El conductor ya está desconectado.";
        }

        // Eliminarlo de la cola de disponibles.
        colaConductores.remove(conductor);

        // Cambiar su estado a desconectado.
        conductor.setEstado("Desconectado");

        return "Has finalizado tu conexión con la plataforma.";
    }


    //consulta la lista de conductores disponibles para asignar viajes, respetando el orden FIFO.
    public ArrayList<Conductor> consultarDisponibles() {
        return new ArrayList<>(colaConductores);
    }


   //la asignación de un conductor a un viaje se realiza respetando el orden FIFO de la cola de conductores disponibles.
   //se utiliza poll() para obtener y eliminar al primer conductor de la cola, asegurando que el siguiente viaje 
   // se asigne al conductor que ha estado esperando más tiempo.
    public Conductor asignarConductor() {

        // Comprobar si existen conductores disponibles.
        if (colaConductores.isEmpty()) {
            return null;
        }

        // Obtener al primer conductor de la cola.
        Conductor conductor = colaConductores.poll();

        // Cambiar su estado porque ahora tiene un viaje asignado.
        conductor.setEstado("Ocupado");

        return conductor;
    }


    //registra la finalización de un viaje por parte de un conductor, actualizando su estado 
    // y agregando la descripción del viaje a su historial.
    public String finalizarViaje(String id, String viaje) {

        Conductor conductor = buscarConductor(id);

        if (conductor == null) {
            return "El conductor no existe.";
        }

        // Solo un conductor ocupado puede finalizar un viaje.
        if (!conductor.getEstado().equals("Ocupado")) {
            return "El conductor no tiene un viaje en curso.";
        }

        // Verificar que exista una descripción del viaje.
        if (viaje == null || viaje.trim().isEmpty()) {
            return "La descripción del viaje es obligatoria.";
        }

        // Guardar la descripción en el historial del conductor.
        conductor.getHistorialViajes().add(viaje);

        // El conductor vuelve a estar disponible.
        conductor.setEstado("Disponible");

        // Se reincorpora al final de la cola, respetando FIFO.
        colaConductores.offer(conductor);

        return "¡El viaje ha finalizado con éxito! "
                + "El conductor fue reincorporado al final de la cola FIFO.";
    }


   //consulta el historial de viajes de un conductor especificio, devolviendo una copia de la lista para proteger los datos originales.
    public ArrayList<String> consultarHistorial(String id) {

        Conductor conductor = buscarConductor(id);

        if (conductor == null) {
            return null;
        }

        // Regresar una copia del historial para proteger el original.
        return new ArrayList<>(conductor.getHistorialViajes());
    }

}
