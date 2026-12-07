
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class GestionUsuarios {

    // Lista que almacena los usuarios registrados en ViajesGo.
    private final List<Usuario> listaUsuarios;

    // Constructor: inicializa la lista de usuarios.
    public GestionUsuarios() {
        this.listaUsuarios = new ArrayList<>();
    }


    // 1. REGISTRAR NUEVO USUARIO
    /*
     * Recibe un objeto Usuario, verifica que su ID no esté registrado
     * y lo agrega a la lista.
     *
     * Devuelve true si se registró correctamente
     * y false si el usuario ya existe.
     */
    public boolean registrarUsuario(Usuario nuevoUsuario) {

        if (buscarUsuarioPorId(nuevoUsuario.getId()) != null) {
            return false;
        }

        listaUsuarios.add(nuevoUsuario);

        return true;
    }


    // 2. BUSCAR USUARIO POR ID
    /*
     * Recorre la lista y busca un usuario mediante su ID.
     *
     * Devuelve el objeto Usuario si lo encuentra.
     * Si no existe, devuelve null.
     */
    public Usuario buscarUsuarioPorId(String id) {

        for (Usuario usuario : listaUsuarios) {

            if (usuario.getId().equalsIgnoreCase(id)) {
                return usuario;
            }
        }

        return null;
    }


    // 3. CONSULTAR DATOS DEL USUARIO
    /*
     * Utiliza el método de búsqueda para recuperar los datos.
     *
     * Devuelve el objeto Usuario o null si no existe.
     * Main.java se encarga de mostrar la información.
     */
    public Usuario consultarDatosUsuario(String id) {

        return buscarUsuarioPorId(id);
    }


    // 4. MODIFICAR INFORMACIÓN PERSONAL
    /*
     * Recibe el ID y los nuevos datos del usuario.
     *
     * Si encuentra al usuario, actualiza sus atributos.
     * Devuelve true si la modificación fue exitosa
     * y false si el usuario no existe.
     */
    public boolean modificarInformacion(String id,
            String nuevoNombre, String nuevoTelefono, String nuevoCorreo) {

        Usuario usuario = buscarUsuarioPorId(id);

        if (usuario == null) {
            return false;
        }

        usuario.setNombre(nuevoNombre);
        usuario.setTelefono(nuevoTelefono);
        usuario.setCorreo(nuevoCorreo);

        return true;
    }


    // 5. CONSULTAR HISTORIAL DE VIAJES
    /*
     * Recibe el ID del usuario y la lista general de viajes.
     *
     * Filtra los viajes que pertenecen al usuario y los almacena
     * en una pila Stack, como solicita el proyecto.
     *
     * Devuelve:
     * - null si el usuario no existe.
     * - Una pila vacía si no tiene viajes.
     * - Una pila con sus viajes si existen registros.
     *
     * Main.java se encarga de recorrer la pila e imprimirla.
     */
    public Stack<Viaje> consultarHistorialViajes(
            String idUsuario, List<Viaje> listaGeneralViajes) {

        // Verificar que el usuario esté registrado.
        Usuario usuario = buscarUsuarioPorId(idUsuario);

        if (usuario == null) {
            return null;
        }

        // Crear la pila que almacenará el historial.
        Stack<Viaje> pilaHistorial = new Stack<>();

        // Recorrer los viajes registrados.
        for (Viaje viaje : listaGeneralViajes) {

            // Agregar únicamente los viajes del usuario solicitado.
            if (viaje.getIdUsuario().equalsIgnoreCase(idUsuario)) {
                pilaHistorial.push(viaje);
            }
        }

        // Devolver la pila a Main.java.
        return pilaHistorial;
    }


    // 6. CONSULTAR CANTIDAD DE VIAJES REALIZADOS
    /*
     * Recibe el ID del usuario y la lista general de viajes.
     *
     * Cuenta cuántos viajes pertenecen al usuario.
     *
     * Devuelve:
     * -1 si el usuario no existe.
     * El número de viajes si el usuario está registrado.
     *
     * Main.java se encarga de imprimir el resultado.
     */
    public int consultarCantidadViajes(
            String idUsuario, List<Viaje> listaGeneralViajes) {

        // Verificar que el usuario exista.
        if (buscarUsuarioPorId(idUsuario) == null) {
            return -1;
        }

        int contador = 0;

        // Contar los viajes asociados al usuario.
        for (Viaje viaje : listaGeneralViajes) {

            if (viaje.getIdUsuario().equalsIgnoreCase(idUsuario)) {
                contador++;
            }
        }

        return contador;
    }

}
