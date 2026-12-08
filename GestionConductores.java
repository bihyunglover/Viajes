
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class GestionConductores {

    /*
     * Lista que almacena todos los conductores registrados
     * en la plataforma ViajesGo.
     */
    private ArrayList<Conductor> conductores;

    /*
     * Cola FIFO que almacena a los conductores disponibles.
     * FIFO significa "primero en entrar, primero en salir".
     * Esto permite asignar los viajes respetando el orden
     * en el que los conductores se conectaron.
     */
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


    /*
     * Busca un conductor mediante su ID.
     *
     * Recibe: el ID del conductor que queremos encontrar.
     * Devuelve: el objeto Conductor si existe; de lo contrario, null.
     *
     * Este método permite reutilizar la búsqueda en otras operaciones,
     * evitando repetir el mismo código varias veces.
     */
    public Conductor buscarConductor(String id) {

        for (Conductor conductor : conductores) {

            // Compara los ID sin distinguir entre mayúsculas y minúsculas.
            if (conductor.getId().equalsIgnoreCase(id)) {
                return conductor;
            }
        }

        // Si termina el recorrido y no encuentra coincidencias.
        return null;
    }


    /*
     * Registra un nuevo conductor.
     *
     * Recibe todos los datos desde Main.java.
     * Aquí únicamente se validan los datos y se registra el conductor.
     *
     * Devuelve un mensaje indicando si el registro fue exitoso
     * o si ocurrió algún problema.
     */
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


    /*
     * Conecta a un conductor a la plataforma.
     *
     * Para conectarse, el conductor debe existir y encontrarse
     * en estado "Desconectado".
     *
     * Si cumple las condiciones, cambia a "Disponible"
     * y se agrega al final de la cola FIFO.
     */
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


    /*
     * Desconecta a un conductor de la plataforma.
     *
     * No se permite desconectar a un conductor que esté realizando
     * un viaje, es decir, que tenga el estado "Ocupado".
     */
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


    /*
     * Consulta únicamente a los conductores que están disponibles.
     *
     * Devuelve una copia de la cola para que Main.java pueda
     * recorrerla y mostrar sus elementos sin modificar la original.
     */
    public ArrayList<Conductor> consultarDisponibles() {
        return new ArrayList<>(colaConductores);
    }


    /*
     * Asigna un conductor para realizar un viaje.
     *
     * La asignación utiliza poll(), que obtiene y elimina
     * al primer conductor de la cola FIFO.
     *
     * Después, su estado cambia a "Ocupado".
     *
     * Devuelve el conductor asignado o null si no hay disponibles.
     */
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

    // Devuelve a un conductor a la cola cuando su viaje se cancela antes de iniciar.
    // Vuelve a estar "Disponible" y entra al final de la cola (FIFO).
     
    public void reincorporarConductor(Conductor conductor) {
        conductor.setEstado("Disponible");
        colaConductores.offer(conductor);
    }

    /*
     * Registra la finalización de un viaje.
     *
     * Recibe el ID del conductor y una descripción del viaje.
     *
     * Si el conductor está ocupado y la descripción es válida,
     * se guarda el viaje en su historial.
     *
     * Finalmente, el conductor vuelve a estar disponible
     * y se agrega al final de la cola FIFO.
     */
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


    /*
     * Consulta el historial de viajes de un conductor.
     *
     * Recibe el ID del conductor.
     * Devuelve una copia de su historial.
     *
     * Si el conductor no existe, devuelve null.
     */
    public ArrayList<String> consultarHistorial(String id) {

        Conductor conductor = buscarConductor(id);

        if (conductor == null) {
            return null;
        }

        // Regresar una copia del historial para proteger el original.
        return new ArrayList<>(conductor.getHistorialViajes());
    }

}
