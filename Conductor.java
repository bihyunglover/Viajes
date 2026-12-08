import java.util.ArrayList;

public class Conductor {

// Datos personales y del vehículo del conductor.
    private String id;
    private String nombre;
    private String telefono;
    private String vehiculo;
    private String placas;
    private String estado;

// Guarda los viajes que ha realizado el conductor.
    private ArrayList<String> historialViajes;

// Constructor: recibe los datos del conductor y los inicializa.
    public Conductor(String id, String nombre, String telefono,
                     String vehiculo, String placas) {

        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.vehiculo = vehiculo;
        this.placas = placas;
        this.estado = "Desconectado";

        historialViajes = new ArrayList<>(); // Crea una lista vacía para su historial de viajes.
    }

    // Métodos get: permiten consultar los datos del conductor.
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

    // Método set: permite actualizar el estado del conductor.
    public void setEstado(String estado) {
        this.estado = estado;
    }

    // Devuelve la lista de viajes realizados por el conductor.
    public ArrayList<String> getHistorialViajes() {
        return historialViajes;
    }

    // Sobrescribe toString() para mostrar los datos del conductor
    // en un formato organizado cuando se imprime el objeto.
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
