public class Viaje {
    private String idViaje;
    private String idUsuario;
    private String origen;
    private String destino;
    private double distancia;
    private String estado;

    public Viaje(String idViaje, String idUsuario, String origen, String destino, double distancia, String estado) {
        this.idViaje = idViaje;
        this.idUsuario = idUsuario;
        this.origen = origen;
        this.destino = destino;
        this.distancia = distancia;
        this.estado = estado;
    }
    public String getIdUsuario() { return idUsuario; }

    @Override
    public String toString() {
        return "Viaje ID: " + idViaje + " | Origen: " + origen + " -&gt; Destino: " + destino + " | Distancia: " + distancia + " km | Estado: " + estado; } }