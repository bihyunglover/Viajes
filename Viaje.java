
public class Viaje {

    private String idViaje;
    private String idUsuario;
    private String origen;
    private String destino;
    private double distancia;
    private String estado;

    // Constructor: recibe y almacena los datos del viaje.
    public Viaje(String idViaje, String idUsuario, String origen,
                 String destino, double distancia, String estado) {

        this.idViaje = idViaje;
        this.idUsuario = idUsuario;
        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;
        this.estado = estado;
    }

    // Getters para consultar la información del viaje.
    public String getIdViaje() {
        return idViaje;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public double getDistancia() {
        return distancia;
    }

    public String getEstado() {
        return estado;
    }

    // Permite actualizar el estado del viaje.
    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Devuelve la información del viaje.
    @Override
    public String toString() {
        return "Viaje ID: " + idViaje
                + " | Usuario: " + idUsuario
                + " | Origen: " + origen
                + " -> Destino: " + destino
                + " | Distancia: " + distancia + " km"
                + " | Estado: " + estado;
    }
}
