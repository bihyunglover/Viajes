
import java.util.ArrayList;
import java.util.List;

// Representa un viaje registrado en el sistema.
public class Viaje {

    // Estados del viaje.
    public static final String SOLICITADO = "Solicitado";
    public static final String ASIGNADO = "Asignado";
    public static final String EN_CURSO = "En curso";
    public static final String COMPLETADO = "Completado";
    public static final String CANCELADO = "Cancelado";

    // Atributos del viaje.
    private String idViaje;
    private String idUsuario;
    private Usuario usuario;
    private Conductor conductor;
    private String origen;
    private String destino;
    private List<String> ruta;
    private double distancia;
    private String estado;


    // CONSTRUCTOR PARA GESTIONVI AJES
    
    public Viaje(String idViaje, Usuario usuario, Conductor conductor,
                 String origen, String destino, List<String> ruta,
                 double distancia) {

        this.idViaje = idViaje;
        this.usuario = usuario;
        this.conductor = conductor;
        this.idUsuario = usuario.getId();
        this.origen = origen;
        this.destino = destino;
        this.ruta = new ArrayList<>(ruta);
        this.distancia = distancia;
        this.estado = SOLICITADO;
    }


    // CONSTRUCTOR COMPATIBLE CON MAIN.JAVA
    

    public Viaje(String idUsuario, String origen,
                 String destino, double distancia) {

        this.idUsuario = idUsuario;
        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;

        this.usuario = null;
        this.conductor = null;

        this.ruta = new ArrayList<>();
        this.ruta.add(origen);
        this.ruta.add(destino);

        this.estado = SOLICITADO;
    }

   
    // GETTERS
    

    public String getIdViaje() {
        return idViaje;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public Usuario getUsuario() {
        return usuario;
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

    public List<String> getRuta() {
        return new ArrayList<>(ruta);
    }

    public String getRutaTexto() {
        return String.join(" -> ", ruta);
    }

    public double getDistancia() {
        return distancia;
    }

    public String getEstado() {
        return estado;
    }

    // SETTERS
    

    public void setIdViaje(String idViaje) {
        this.idViaje = idViaje;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    
    // REPRESENTACIÓN DEL VIAJE
    

    @Override
    public String toString() {

        return "----------------------------------"
                + "\nID del viaje: " + idViaje
                + "\nID del usuario: " + idUsuario
                + "\nUsuario: " + (usuario != null
                    ? usuario.getNombre() : "No disponible")
                + "\nConductor: " + (conductor != null
                    ? conductor.getNombre() : "No asignado")
                + "\nOrigen: " + origen
                + "\nDestino: " + destino
                + "\nRuta: " + getRutaTexto()
                + "\nDistancia: " + distancia + " km"
                + "\nEstado: " + estado
                + "\n----------------------------------";
    }
}
