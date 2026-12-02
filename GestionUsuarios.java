import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
//prueba 111111

//000000000000

public class GestionUsuarios {
    private final List<Usuario> listaUsuarios;

    public GestionUsuarios() {
        this.listaUsuarios = new ArrayList<>();
    }

    // 1. registro de nuevo usuario
    public boolean registrarUsuario(Usuario nuevoUsuario) {
        if (buscarUsuarioPorId(nuevoUsuario.getId()) != null) {
            System.out.println("Error: Ya existe un usuario con el ID " + nuevoUsuario.getId());
            return false;
        }
        listaUsuarios.add(nuevoUsuario);
        System.out.println("Usuario registrado exitosamente. ");
        return true;
    }

    //2. buscar usuarios por id
    public Usuario buscarUsuarioPorId(String id) {
        for (Usuario u : listaUsuarios) {
            if (u.getId().equalsIgnoreCase(id)) {
                return u;
            }
        }
        return null;
    }

    //3. consultar los datos
    public Usuario consultarDatosUsuario(String id) {
        Usuario u = buscarUsuarioPorId(id);
        return u;
    }

    //4. modificar infopersornal
    public void modificarInformacion(String id, String nuevoNombre, String nuevoTelefono, String nuevoCorreo) {
        Usuario u = buscarUsuarioPorId(id);
        if (u != null) {
            u.setNombre(nuevoNombre);
            u.setTelefono(nuevoTelefono);
            u.setCorreo(nuevoCorreo);
            System.out.println("Información del usuario actualizada correctamente.");
            return;
        }
        System.out.println("No se pudo modificar: Usuario no encontrado.");
    }

    //5. historial de viajes (si o si pilas)
    public void consultarHistorialViajes(String idUsuario, List<Viaje> listaGeneralViajes) {
        Usuario u = buscarUsuarioPorId(idUsuario);
        if (u == null) {
            System.out.println("Este usuario no existe.");
            return;
        }
        Stack<Viaje> pilaHistorial = new Stack<>();

        for (Viaje v : listaGeneralViajes) {
            if (v.getIdUsuario().equalsIgnoreCase(idUsuario)) {
                pilaHistorial.push(v);
            }
        }
        if (pilaHistorial.isEmpty()) {
            System.out.println("El usuario no tiene viajes en su historial.");
            return;
        }
        System.out.println("--- HISTORIAL DE VIAJES (ID: " + idUsuario + ") ---");
        while (!pilaHistorial.isEmpty()) {
            System.out.println(pilaHistorial.pop());
        }
    }

    //6. consultar viajes realizados
    public void consultarCantidadViajes(String idUsuario, List<Viaje> listaGeneralViajes) {
        int contador = 0;
        for (Viaje v : listaGeneralViajes) {
            if (v.getIdUsuario().equalsIgnoreCase(idUsuario)) {
                contador++;
            }
        }
        System.out.println("El usuario " + idUsuario + " ha realizado un total de " + contador + " viaje(s).");
    }
}
