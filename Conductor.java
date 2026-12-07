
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

    public void mostrarInformacion() {

        System.out.println("\n===== DATOS DEL CONDUCTOR =====");
        System.out.println("ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Telefono: " + telefono);
        System.out.println("Vehiculo: " + vehiculo);
        System.out.println("Placas: " + placas);
        System.out.println("Estado: " + estado);
        System.out.println("===============================");
    }
}
