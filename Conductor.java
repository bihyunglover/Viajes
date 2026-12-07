
import java.util.ArrayList;

public class Conductor {

    private String id;
    private String nombre;
    private String telefono;
    private String vehiculo;
    private String placas;
    private String estado;

    private ArrayList<String> historialViajes;

    public Conductor(String id, String nombre, String telefono,
                     String vehiculo, String placas) {

        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.vehiculo = vehiculo;
        this.placas = placas;
        this.estado = "Desconectado";

        historialViajes = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getVehiculo() {
        return vehiculo;
    }

    public String getPlacas() {
        return placas;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public ArrayList<String> getHistorialViajes() {
        return historialViajes;
    }

    @Override
    public String toString() {
        return "\n===== DATOS DEL CONDUCTOR ====="
                + "\nID: " + id
                + "\nNombre: " + nombre
                + "\nTelefono: " + telefono
                + "\nVehiculo: " + vehiculo
                + "\nPlacas: " + placas
                + "\nEstado: " + estado
                + "\n===============================";
    }
}
