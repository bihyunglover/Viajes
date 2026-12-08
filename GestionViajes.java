import java.util.ArrayList;
import java.util.List;

// Gestión de solicitudes de viaje.
// Coordina a GestionUsuarios, GestionConductores y GestionMapa para solicitar, iniciar, completar y cancelar viajes.

public class GestionViajes {

    // Lista general donde se almacenan todos los viajes.
    private final List<Viaje> listaViajes;

    // Gestiones de los demás módulos que necesita este módulo.
    private final GestionUsuarios gestionUsuarios;
    private final GestionConductores gestionConductores;
    private final GestionMapa gestionMapa;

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
     // Procesa la solicitud de un viaje siguiendo los pasos del módulo.
     // Devuelve un ResultadoSolicitud: con el Viaje si todo salió bien o con el mensaje del error si alguna validación falló.
     
    public ResultadoSolicitud solicitarViaje(String idUsuario, String idOrigen, String idDestino) {

        // 1. Validar que el usuario exista.
        Usuario usuario = gestionUsuarios.buscarUsuarioPorId(idUsuario);
        if (usuario == null) {
            return new ResultadoSolicitud(null, "El usuario no está registrado.");
        }

        // 2. Validar que las ubicaciones existan.
        if (!gestionMapa.existeUbicacion(idOrigen) || !gestionMapa.existeUbicacion(idDestino)) {
            return new ResultadoSolicitud(null, "El origen o el destino no existen en el mapa.");
        }

        // 3. Verificar que origen y destino sean diferentes.
        if (idOrigen.trim().equalsIgnoreCase(idDestino.trim())) {
            return new ResultadoSolicitud(null, "El origen y el destino deben ser diferentes.");
        }

        // 4. Verificar que exista al menos un conductor disponible.
        if (gestionConductores.consultarDisponibles().isEmpty()) {
            return new ResultadoSolicitud(null, "No hay conductores disponibles por el momento.");
        }

        // 5. Calcular la ruta más corta (Dijkstra).
        // Se calcula antes de sacar al conductor de la cola: si no hay ruta, el conductor conserva su turno y no queda ocupado sin viaje.
        Ruta ruta = gestionMapa.calcularRutaMasCorta(idOrigen, idDestino);
        if (ruta == null) {
            return new ResultadoSolicitud(null, "No hay una ruta disponible entre las ubicaciones.");
        }

        // 6. Obtener al conductor que está al frente de la cola (FIFO).
        Conductor conductor = gestionConductores.asignarConductor();

        // 7. Registrar la solicitud como un viaje.
        // La ruta se guarda con nombres de ubicaciones para que sea legible.
        List<String> nombresRuta = new ArrayList<>();
        for (String id : ruta.getUbicaciones()) {
            nombresRuta.add(gestionMapa.obtenerNombre(id));
        }

        String idViaje = String.format("V%03d", listaViajes.size() + 1);
        Viaje viaje = new Viaje(
                idViaje,
                usuario,
                conductor,
                gestionMapa.obtenerNombre(idOrigen),
                gestionMapa.obtenerNombre(idDestino),
                nombresRuta,
                ruta.getDistanciaTotal()
        );
        viaje.setEstado(Viaje.ASIGNADO); // Ya tiene conductor asignado.
        listaViajes.add(viaje);

        // 8. Main se encarga de mostrar la información del viaje.
        return new ResultadoSolicitud(viaje, "Viaje registrado correctamente.");
    }

    // =====================================================
    // 2. CAMBIOS DE ESTADO DEL VIAJE
    // =====================================================
      //El conductor inicia el recorrido: Asignado -> En curso. Y devuelve un mensaje con el resultado.
  
    public String iniciarViaje(String idViaje) {
        Viaje viaje = buscarViaje(idViaje);

        if (viaje == null) {
            return "El viaje no existe.";
        }
        if (!viaje.getEstado().equals(Viaje.ASIGNADO)) {
            return "Solo se puede iniciar un viaje en estado Asignado. Estado actual: "
                    + viaje.getEstado();
        }

        viaje.setEstado(Viaje.EN_CURSO);
        return "El viaje " + viaje.getIdViaje() + " está en curso.";
    }

     // El conductor marca el viaje como completado: En curso -> Completado.
     // GestionConductores guarda el viaje en su historial y reincorpora al conductor al final de la cola FIFO.
     
    public String completarViaje(String idViaje) {
        Viaje viaje = buscarViaje(idViaje);

        if (viaje == null) {
            return "El viaje no existe.";
        }
        if (!viaje.getEstado().equals(Viaje.EN_CURSO)) {
            return "Solo se puede completar un viaje En curso. Estado actual: "
                    + viaje.getEstado();
        }

        // Descripción que se guarda en el historial del conductor.
        String descripcion = "Viaje " + viaje.getIdViaje() + ": "
                + viaje.getRutaTexto() + " (" + viaje.getDistancia() + " km)";

        String resultado = gestionConductores.finalizarViaje(
                viaje.getConductor().getId(), descripcion);

        // Si el conductor quedó disponible, la finalización fue exitosa.
        if (viaje.getConductor().getEstado().equals("Disponible")) {
            viaje.setEstado(Viaje.COMPLETADO);
        }
        return resultado;
    }

    // Cancela un viaje que aún no inicia: Asignado -> Cancelado.
    // El conductor vuelve al final de la cola.
     
    public String cancelarViaje(String idViaje) {
        Viaje viaje = buscarViaje(idViaje);

        if (viaje == null) {
            return "El viaje no existe.";
        }
        if (!viaje.getEstado().equals(Viaje.ASIGNADO)) {
            return "Solo se puede cancelar un viaje en estado Asignado. Estado actual: "
                    + viaje.getEstado();
        }

        viaje.setEstado(Viaje.CANCELADO);
        gestionConductores.reincorporarConductor(viaje.getConductor());
        return "El viaje " + viaje.getIdViaje()
                + " fue cancelado. El conductor volvió al final de la cola.";
    }

    // =====================================================
    // 3. CONSULTAS
    // =====================================================

    // Busca un viaje por su ID. Devuelve null si no existe.
    public Viaje buscarViaje(String idViaje) {
        for (Viaje viaje : listaViajes) {
            if (viaje.getIdViaje().equalsIgnoreCase(idViaje.trim())) {
                return viaje;
            }
        }
        return null;
    }

    // Devuelve una copia de la lista general de viajes.
    public List<Viaje> consultarViajes() {
        return new ArrayList<>(listaViajes);
    }
}
