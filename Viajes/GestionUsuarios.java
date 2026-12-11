
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class GestionUsuarios {

    // Lista que almacena los usuarios registrados en ViajesGo.
    private final List<Usuario> listaUsuarios;

    // Constructor: inicializa la lista de usuarios.
    public GestionUsuarios() {
        listaUsuarios = new ArrayList<>();
    }

   
    public boolean registrarUsuario(Usuario nuevoUsuario) {

        if (buscarUsuarioPorId(nuevoUsuario.getId()) != null) {
            return false;
        }

        listaUsuarios.add(nuevoUsuario);

        return true;
    }

  
    public Usuario buscarUsuarioPorId(String id) {

        for (Usuario usuario : listaUsuarios) {

            if (usuario.getId().equalsIgnoreCase(id)) {
                return usuario;
            }
        }

        return null;
    }

      
    public Usuario consultarDatosUsuario(String id) {

        return buscarUsuarioPorId(id);
    }

   
    public boolean modificarInformacion(
            String id,
            String nuevoNombre,
            String nuevoTelefono,
            String nuevoCorreo) {

        Usuario usuario = buscarUsuarioPorId(id);

        if (usuario == null) {
            return false;
        }

        usuario.setNombre(nuevoNombre);
        usuario.setTelefono(nuevoTelefono);
        usuario.setCorreo(nuevoCorreo);

        return true;
    }

    
    public Stack<Viaje> consultarHistorialViajes(
            String idUsuario,
            List<Viaje> listaGeneralViajes) {

        // Primero verificamos que el usuario esté registrado.
        Usuario usuario = buscarUsuarioPorId(idUsuario);

        if (usuario == null) {
            return null;
        }

        // Crear una pila para almacenar sus viajes.
        Stack<Viaje> pilaHistorial = new Stack<>();

        // Recorrer todos los viajes registrados.
        for (Viaje viaje : listaGeneralViajes) {

            // Comprobar que el viaje pertenezca al usuario.
            if (viaje.getIdUsuario().equalsIgnoreCase(idUsuario)) {

                // Agregar el viaje a la pila.
                pilaHistorial.push(viaje);
            }
        }

        // Devolver la pila a Main.java.
        return pilaHistorial;
    }

  
     
    public int consultarCantidadViajes(
            String idUsuario,
            List<Viaje> listaGeneralViajes) {

        // Verificar que el usuario exista.
        if (buscarUsuarioPorId(idUsuario) == null) {
            return -1;
        }

        // Variable que acumula la cantidad de viajes.
        int contador = 0;

        // Recorrer los viajes y contar los correspondientes al usuario.
        for (Viaje viaje : listaGeneralViajes) {

            if (viaje.getIdUsuario().equalsIgnoreCase(idUsuario)) {
                contador++;
            }
        }

        // Devolver la cantidad total.
        return contador;
    }

}
