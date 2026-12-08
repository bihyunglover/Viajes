import java.util.ArrayList;
import java.util.List;

// Representa un viaje solicitado.
// Guarda el usuario, el conductor asignado, la ruta calculada y el estado.
     
public class Viaje {

    // Estados posibles del viaje.
    public static final String SOLICITADO = "Solicitado";
    public static final String ASIGNADO = "Asignado";
    public static final String EN_CURSO = "En curso";
    public static final String COMPLETADO = "Completado";
    public static final String CANCELADO = "Cancelado";

    private final String idViaje;
    private final Usuario usuario;
    private final Conductor conductor;
    private final String origen;        // Nombre de la ubicación inicial
    private final String destino;       // Nombre de la ubicación final
    private final List<String> ruta;    // Nombres de las ubicaciones recorridas, en orden
    private final double distancia;     // Distancia total en km
    private String estado;

    // Constructor: todo viaje nace con el estado "Solicitado".
    public Viaje(String idViaje, Usuario usuario, Conductor conductor,
                 String origen, String destino, List<String> ruta, double distancia) {
        this.idViaje = idViaje;
        this.usuario = usuario;
        this.conductor = conductor;
        this.origen = origen;
        this.destino = destino;
        this.ruta = new ArrayList<>(ruta);
        this.distancia = distancia;
        this.estado = SOLICITADO;
    }

    public String getIdViaje() {
        return idViaje;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    // Lo usa GestionUsuarios para filtrar el historial de cada usuario.
    public String getIdUsuario() {
        return usuario.getId();
    }

    public Conductor getConductor() {
        return conductor;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    // Devuelve una copia de la ruta para proteger la lista original.
    public List<String> getRuta() {
        return new ArrayList<>(ruta);
    }

    // Devuelve la ruta como texto: "Centro -> Universidad -> Parque".
    public String getRutaTexto() {
        return String.join(" -> ", ruta);
    }

    public double getDistancia() {
        return distancia;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Devuelve la información completa del viaje (también sirve para el historial).
    @Override
    public String toString() {
        return "--------------------------------------"
                + "\nViaje ID: " + idViaje
                + "\nUsuario: " + usuario.getId() + " (" + usuario.getNombre() + ")"
                + "\nConductor: " + conductor.getId() + " (" + conductor.getNombre() + ")"
                + "\nOrigen: " + origen + " | Destino: " + destino
                + "\nRuta: " + getRutaTexto()
                + "\nDistancia: " + distancia + " km"
                + "\nEstado: " + estado
                + "\n--------------------------------------";
    }
}
