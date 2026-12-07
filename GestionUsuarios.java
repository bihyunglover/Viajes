import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class GestionUsuarios {
    private final List<Usuario> listaUsuarios;

    public GestionUsuarios() {
        listaUsuarios = new ArrayList<>();
    }

    // 1. Registrar usuario. Devuelve false si el ID ya existe.
    public boolean registrarUsuario(Usuario nuevoUsuario) {
        if (buscarUsuarioPorId(nuevoUsuario.getId()) != null) {
            return false;
        }
        listaUsuarios.add(nuevoUsuario);
        return true;
    }

    // 2. Buscar usuario. Devuelve null si no existe.
    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario u : listaUsuarios) {
            if (u.getId().equalsIgnoreCase(id)) {
                return u;
            }
        }
        return null;
    }

    // 3. Consultar datos. Devuelve el objeto, no lo imprime.
    public Usuario consultarDatosUsuario(String id) {
        return buscarUsuarioPorId(id);
    }

    // 4. Modificar datos. Devuelve true si se actualizo el usuario.
    public boolean modificarInformacion(String id, String nuevoNombre,
            String nuevoTelefono, String nuevoCorreo) {
        Usuario u = buscarUsuarioPorId(id);
        if (u == null) {
            return false;
        }
        u.setNombre(nuevoNombre);
        u.setTelefono(nuevoTelefono);
        u.setCorreo(nuevoCorreo);
        return true;
    }

    // 5. Construir la pila del historial. null indica usuario inexistente.
    // Una pila vacia indica que el usuario existe, pero no tiene viajes.
    public Stack<Viaje> consultarHistorialViajes(String idUsuario,
            List<Viaje> listaGeneralViajes) {
        if (buscarUsuarioPorId(idUsuario) == null) {
            return null;
        }
        Stack<Viaje> pilaHistorial = new Stack<>();
        for (Viaje v : listaGeneralViajes) {
            if (v.getIdUsuario().equalsIgnoreCase(idUsuario)) {
                pilaHistorial.push(v);
            }
        }
        return pilaHistorial;
    }

    // 6. Contar viajes asociados al usuario, como en el codigo original.
    // Devuelve -1 si el usuario no existe.
    public int consultarCantidadViajes(String idUsuario,
            List<Viaje> listaGeneralViajes) {
        if (buscarUsuarioPorId(idUsuario) == null) {
            return -1;
        }
        int contador = 0;
        for (Viaje v : listaGeneralViajes) {
            if (v.getIdUsuario().equalsIgnoreCase(idUsuario)) {
                contador++;
            }
        }
        return contador;
    }
}
