
import java.util.ArrayList;
import java.util.List;

// =====================================================
// GESTIÓN DE VIAJES
// MÓDULO 4: Administración de solicitudes de viaje.
// INTEGRACIÓN CON MÓDULO 5: Cálculo de rutas mediante Dijkstra.
// =====================================================
//
// Esta clase coordina los módulos de usuarios, conductores
// y mapa para registrar y administrar los viajes.
//
// IMPORTANTE:
// Esta clase no imprime información en consola.
// Recibe datos, procesa operaciones y devuelve resultados.
// Main.java se encarga de mostrar los mensajes al usuario.
//

public class GestionViajes {

    // Lista general donde se almacenan los viajes.
    private final List<Viaje> listaViajes;

    // Referencias a las gestiones de los demás módulos.
    private final GestionUsuarios gestionUsuarios;
    private final GestionConductores gestionConductores;
    private final GestionMapa gestionMapa;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public GestionViajes(GestionUsuarios gestionUsuarios,
                         GestionConductores gestionConductores,
                         GestionMapa gestionMapa) {

        this.listaViajes = new ArrayList<>();
        this.gestionUsuarios = gestionUsuarios;
        this.gestionConductores = gestionConductores;
        this.gestionMapa = gestionMapa;
    }

    // =====================================================
    // 1. SOLICITAR VIAJE
    // =====================================================
    //
    // Recibe el ID del usuario, el origen y el destino.
    //
    // Valida los datos, comprueba la disponibilidad de
    // conductores, solicita la ruta más corta a GestionMapa
    // y registra el viaje.
    //
    // Devuelve un ResultadoSolicitud para que Main.java
    // pueda mostrar el resultado de la operación.

    public ResultadoSolicitud solicitarViaje(
            String idUsuario, String idOrigen, String idDestino) {

        // Validar que los datos no estén vacíos.
        if (idUsuario == null || idOrigen == null || idDestino == null
                || idUsuario.trim().isEmpty()
                || idOrigen.trim().isEmpty()
                || idDestino.trim().isEmpty()) {

            return new ResultadoSolicitud(
                    null, "Todos los datos de la solicitud son obligatorios.");
        }

        // Normalizar los datos recibidos.
        idUsuario = idUsuario.trim();
        idOrigen = idOrigen.trim();
        idDestino = idDestino.trim();

        // 1. Verificar que el usuario esté registrado.
        Usuario usuario =
                gestionUsuarios.buscarUsuarioPorId(idUsuario);

        if (usuario == null) {
            return new ResultadoSolicitud(
                    null, "El usuario no está registrado.");
        }

        // 2. Verificar que las ubicaciones existan.
        if (!gestionMapa.existeUbicacion(idOrigen)
                || !gestionMapa.existeUbicacion(idDestino)) {

            return new ResultadoSolicitud(
                    null, "El origen o el destino no existen en el mapa.");
        }

        // 3. Verificar que el origen y el destino sean diferentes.
        if (idOrigen.equalsIgnoreCase(idDestino)) {
            return new ResultadoSolicitud(
                    null, "El origen y el destino deben ser diferentes.");
        }

        // 4. Comprobar que existan conductores disponibles.
        if (gestionConductores.consultarDisponibles().isEmpty()) {
            return new ResultadoSolicitud(
                    null, "No hay conductores disponibles por el momento.");
        }

        // 5. Calcular la ruta más corta mediante Dijkstra.
        // Se calcula antes de asignar al conductor para evitar
        // ocuparlo cuando no existe una ruta disponible.

        Ruta ruta = gestionMapa.calcularRutaMasCorta(
                idOrigen, idDestino);

        if (ruta == null) {
            return new ResultadoSolicitud(
                    null, "No hay una ruta disponible entre las ubicaciones.");
        }

        // 6. Convertir los identificadores de la ruta
        // en nombres de ubicaciones para guardar el recorrido.

        List<String> nombresRuta = new ArrayList<>();

        for (String id : ruta.getUbicaciones()) {
            nombresRuta.add(gestionMapa.obtenerNombre(id));
        }

        // 7. Asignar el conductor que se encuentra
        // al frente de la cola FIFO.

        Conductor conductor = gestionConductores.asignarConductor();

        if (conductor == null) {
            return new ResultadoSolicitud(
                    null, "No fue posible asignar un conductor disponible.");
        }

        // 8. Generar un identificador consecutivo para el viaje.
        String idViaje = String.format(
                "V%03d", listaViajes.size() + 1);

        // 9. Crear el objeto Viaje con todos sus datos.
        Viaje viaje = new Viaje(
                idViaje,
                usuario,
                conductor,
                gestionMapa.obtenerNombre(idOrigen),
                gestionMapa.obtenerNombre(idDestino),
                nombresRuta,
                ruta.getDistanciaTotal()
        );

        // 10. Cambiar el estado a Asignado.
        viaje.setEstado(Viaje.ASIGNADO);

        // 11. Agregar el viaje a la lista general.
        listaViajes.add(viaje);

        // Devolver el resultado a Main.java.
        return new ResultadoSolicitud(
                viaje, "Viaje registrado correctamente.");
    }

    // =====================================================
    // 2. INICIAR VIAJE
    // =====================================================
    //
    // Cambia el estado de Asignado a En curso.

    public String iniciarViaje(String idViaje) {

        Viaje viaje = buscarViaje(idViaje);

        if (viaje == null) {
            return "El viaje no existe.";
        }

        if (!viaje.getEstado().equals(Viaje.ASIGNADO)) {
            return "Solo se puede iniciar un viaje en estado Asignado. "
                    + "Estado actual: " + viaje.getEstado();
        }

        viaje.setEstado(Viaje.EN_CURSO);

        return "El viaje " + viaje.getIdViaje()
                + " está en curso.";
    }

    // =====================================================
    // 3. COMPLETAR VIAJE
    // =====================================================
    //
    // Cambia el estado de En curso a Completado.
    // También registra el viaje en el historial del conductor
    // y lo reincorpora al final de la cola FIFO.

    public String completarViaje(String idViaje) {

        Viaje viaje = buscarViaje(idViaje);

        if (viaje == null) {
            return "El viaje no existe.";
        }

        if (!viaje.getEstado().equals(Viaje.EN_CURSO)) {
            return "Solo se puede completar un viaje En curso. "
                    + "Estado actual: " + viaje.getEstado();
        }

        // Crear la descripción que se almacenará
        // en el historial del conductor.
        String descripcion = "Viaje " + viaje.getIdViaje()
                + ": " + viaje.getRutaTexto()
                + " (" + viaje.getDistancia() + " km)";

        // Registrar la finalización del viaje.
        String resultado = gestionConductores.finalizarViaje(
                viaje.getConductor().getId(),
                descripcion
        );

        // Si el conductor volvió a estar disponible,
        // la finalización se realizó correctamente.
        if (viaje.getConductor().getEstado().equals("Disponible")) {
            viaje.setEstado(Viaje.COMPLETADO);
        }

        return resultado;
    }

    // =====================================================
    // 4. CANCELAR VIAJE
    // =====================================================
    //
    // Permite cancelar un viaje que todavía no ha iniciado.
    // El conductor vuelve al final de la cola FIFO.

    public String cancelarViaje(String idViaje) {

        Viaje viaje = buscarViaje(idViaje);

        if (viaje == null) {
            return "El viaje no existe.";
        }

        if (!viaje.getEstado().equals(Viaje.ASIGNADO)) {
            return "Solo se puede cancelar un viaje en estado Asignado. "
                    + "Estado actual: " + viaje.getEstado();
        }

        // Cambiar el estado del viaje.
        viaje.setEstado(Viaje.CANCELADO);

        // Liberar al conductor y reincorporarlo al final de la cola.
        gestionConductores.finalizarViaje(
                viaje.getConductor().getId(),
                "Viaje " + viaje.getIdViaje() + " cancelado.");

        return "El viaje " + viaje.getIdViaje()
                + " fue cancelado. El conductor volvió al final de la cola.";
    }

    // =====================================================
    // 5. BUSCAR VIAJE POR IDENTIFICADOR
    // =====================================================
    //
    // Recorre la lista general y busca el viaje solicitado.
    // Devuelve null cuando no encuentra coincidencias.

    public Viaje buscarViaje(String idViaje) {

        if (idViaje == null || idViaje.trim().isEmpty()) {
            return null;
        }

        for (Viaje viaje : listaViajes) {

            if (viaje.getIdViaje().equalsIgnoreCase(idViaje.trim())) {
                return viaje;
            }
        }

        return null;
    }

    // =====================================================
    // 6. CONSULTAR VIAJES REGISTRADOS
    // =====================================================
    //
    // Devuelve una copia de la lista general de viajes.
    // Main.java se encarga de mostrar la información.

    public List<Viaje> consultarViajes() {
        return new ArrayList<>(listaViajes);
    }
}
