
public class Usuario {

    private String id;
    private String nombre;
    private String telefono;
    private String correo;

    // Constructor: recibe y almacena los datos del usuario.
    public Usuario(String id, String nombre, String telefono, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Getters y setters.
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    // Devuelve los datos del usuario en formato de texto.
    @Override
    public String toString() {
        return "ID: " + id
                + " | Nombre: " + nombre
                + " | Teléfono: " + telefono
                + " | Correo: " + correo;
    }
}
