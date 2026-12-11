import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;


 // Esta clase administra el mapa de la ciudad utilizando un grafo ponderado no dirigido, donde las ubicaciones se conectan mediante distancias.
 // Se encarga de almacenar, registrar y consultar los datos del mapa. La impresión de resultados se realiza desde Main.java.
 
public class GestionMapa {

    // Guarda el ID y el nombre de cada ubicación.
    // LinkedHashMap permite conservar el orden en que se registraron.
    private final Map<String, String> ubicaciones;

    // Guarda las conexiones de cada ubicación con sus vecinos y sus distancias.
    // Representa la lista de adyacencia del grafo.
    private final Map<String, Map<String, Double>> conexiones;

    // Inicializa los mapas y carga las ubicaciones y calles de ejemplo.
    public GestionMapa() {
        ubicaciones = new LinkedHashMap<>();
        conexiones = new HashMap<>();
        cargarMapaInicial();
    }

    // Convierte los ID a mayúsculas y elimina espacios innecesarios. Así se evita que "a", "A" y " A " se consideren diferentes.
    private String normalizar(String id) {
        return id == null ? "" : id.trim().toUpperCase();
    }

    // Registra automáticamente las 7 ubicaciones y las 11 conexiones iniciales.
    private void cargarMapaInicial() {
        String[][] lugares = {
            {"A", "Centro"}, {"B", "Hospital"}, {"C", "Universidad"}, {"D", "Aeropuerto"},
            {"E", "Parque"}, {"F", "Terminal"}, {"G", "Mercado"}
        };
        for (String[] lugar : lugares) {
            registrarUbicacion(lugar[0], lugar[1]);
        }

        Object[][] calles = {
            {"A", "B", 4.0}, {"A", "C", 2.0}, {"B", "C", 1.0}, {"B", "D", 5.0},
            {"C", "D", 8.0}, {"C", "E", 12.0}, {"D", "E", 2.0}, {"D", "F", 6.0},
            {"E", "F", 3.0}, {"E", "G", 4.0}, {"F", "G", 1.0}
        };
        for (Object[] calle : calles) {
            registrarConexion((String) calle[0], (String) calle[1], (double) calle[2]);
        }
    }

    // =====================================================
    // 1. REGISTRO Y CONSULTA DE UBICACIONES
    // =====================================================
     // Agrega una nueva ubicación al mapa.
     // Primero verifica que el ID y el nombre sean válidos y que no exista otra ubicación con el mismo ID.
     // Si todo es correcto, guarda la ubicación y crea su espacio para almacenar futuras conexiones.

    public String registrarUbicacion(String id, String nombre) {
        String clave = normalizar(id);

        if (clave.isEmpty() || nombre == null || nombre.trim().isEmpty()) {
            return "Error: El ID y el nombre son obligatorios.";
        }
        if (ubicaciones.containsKey(clave)) {
            return "Error: Ya existe una ubicación con ese ID.";
        }

        ubicaciones.put(clave, nombre.trim());
        conexiones.put(clave, new TreeMap<>()); // Crea una lista vacía para guardar los vecinos de la nueva ubicación.
        return "Ubicación registrada correctamente.";
    }

    // Comprueba si una ubicación ya está registrada utilizando su ID.
    public boolean existeUbicacion(String id) {
        return ubicaciones.containsKey(normalizar(id));
    }

    // Busca una ubicación por su ID y devuelve su nombre.
    // Si no encuentra el ID, devuelve null.
    public String obtenerNombre(String id) {
        return ubicaciones.get(normalizar(id));
    }

    // Devuelve todas las ubicaciones registradas con sus respectivos ID y nombres.
    // Se crea una copia para evitar modificar directamente el mapa original.
    public Map<String, String> obtenerUbicaciones() {
        return new LinkedHashMap<>(ubicaciones);
    }

    // =====================================================
    // 2. REGISTRO Y CONSULTA DE CONEXIONES
    // =====================================================
     // Agrega una calle que conecta dos ubicaciones.
     // Verifica que ambas ubicaciones existan, que sean diferentes y que la distancia sea válida.
     // Como el grafo es no dirigido, cada conexión se guarda en los dos sentidos. Por ejemplo, si A se conecta con B, también se registra B con A.
     
    public String registrarConexion(String origen, String destino, double distancia) {
        String o = normalizar(origen);
        String d = normalizar(destino);

        if (!ubicaciones.containsKey(o) || !ubicaciones.containsKey(d)) {
            return "Error: Alguna de las ubicaciones no existe.";
        }
        if (o.equals(d)) {
            return "Error: No se puede conectar una ubicación consigo misma.";
        }
        // Comprueba que la distancia sea válida: no puede ser negativa, infinita ni un valor indefinido (NaN).
        if (Double.isNaN(distancia) || Double.isInfinite(distancia) || distancia < 0) {
            return "Error: La distancia debe ser un número mayor o igual a cero.";
        }
        // Evita registrar dos veces la misma conexión.
        if (conexiones.get(o).containsKey(d)) {
            return "Error: Esa conexión ya existe.";
        }

        // Guarda la distancia desde el origen hasta el destino.
        conexiones.get(o).put(d, distancia);

        // Guarda también la conexión inversa porque las calles son de doble sentido.
        conexiones.get(d).put(o, distancia);
        return "Conexión registrada correctamente.";
    }

     // Busca todas las conexiones de una ubicación específica.
     // Devuelve los ID de sus vecinos junto con las distancias correspondientes.
     // Si la ubicación no existe, devuelve null.
     // Si existe, pero no tiene calles conectadas, devuelve un mapa vacío.
    
    public Map<String, Double> obtenerConexiones(String id) {
        Map<String, Double> vecinos = conexiones.get(normalizar(id));
        if (vecinos == null) {
            return null;
        }
        return new LinkedHashMap<>(vecinos);
    }

    // =====================================================
    // 3. CÁLCULO DE LA RUTA MÁS CORTA (DIJKSTRA)
    // =====================================================
     // Calcula cuál es el camino de menor distancia entre dos ubicaciones.
     // Utiliza el algoritmo de Dijkstra, que compara las distancias para encontrar la ruta más corta desde un punto de origen.
     // Devuelve un objeto Ruta con el recorrido y la distancia total. Si alguna ubicación no existe o no hay conexión entre ellas, devuelve null.

    public Ruta calcularRutaMasCorta(String origen, String destino) {
        String o = normalizar(origen);
        String d = normalizar(destino);

        // Comprueba que tanto el origen como el destino estén registrados.
        if (!ubicaciones.containsKey(o) || !ubicaciones.containsKey(d)) {
            return null;
        }

        // Almacena la menor distancia encontrada desde el origen hasta cada ubicación.
        Map<String, Double> distancia = new HashMap<>();

        // Guarda el ID de la ubicación anterior en el camino más corto encontrado.
        Map<String, String> padre = new HashMap<>();

        // Almacena las ubicaciones que ya fueron revisadas y cuya distancia quedó definida.
        Set<String> visitados = new HashSet<>();

        // Asigna inicialmente infinito a todas las ubicaciones, porque todavía no se conoce la distancia para llegar a ellas.
        for (String id : ubicaciones.keySet()) {
            distancia.put(id, Double.POSITIVE_INFINITY);
        }

        // La distancia para llegar al punto de origen siempre es cero.
        distancia.put(o, 0.0);

        // Repite el proceso hasta encontrar el destino o quedarse sin ubicaciones alcanzables.
        while (true) {

            // Busca la ubicación que todavía no se ha visitado y que tenga la menor distancia acumulada desde el origen.
            String actual = null;
            for (String id : ubicaciones.keySet()) {
                if (!visitados.contains(id)
                        && distancia.get(id) < Double.POSITIVE_INFINITY
                        && (actual == null || distancia.get(id) < distancia.get(actual))) {
                    actual = id;
                }
            }

            // Si no hay más ubicaciones disponibles para revisar, termina el algoritmo.
            if (actual == null) {
                break;
            }

            // Marca la ubicación actual como visitada para no procesarla nuevamente.
            visitados.add(actual);

            // Si la ubicación actual es el destino, ya se encontró la ruta más corta.
            if (actual.equals(d)) {
                break;
            }

            // Revisa todas las ubicaciones que están conectadas con la ubicación actual.
            for (Map.Entry<String, Double> vecino : conexiones.get(actual).entrySet()) {
                String idVecino = vecino.getKey();

                // Si el vecino ya fue visitado, no es necesario volver a revisarlo.
                if (visitados.contains(idVecino)) {
                    continue;
                }

                // Calcula la distancia total pasando por la ubicación actual.
                double nueva = distancia.get(actual) + vecino.getValue();

                // Si el nuevo camino es más corto que el que se tenía registrado, actualiza la distancia y guarda desde qué ubicación se llegó.
                if (nueva < distancia.get(idVecino)) {
                    distancia.put(idVecino, nueva);
                    padre.put(idVecino, actual);
                }
            }
        }

        // Si la distancia del destino sigue siendo infinita, significa que no se encontró ningún camino para llegar a él.
        if (distancia.get(d) == Double.POSITIVE_INFINITY) {
            return null;
        }

        // Reconstruye el recorrido comenzando desde el destino y siguiendo los padres hasta llegar al origen.
        // addFirst coloca cada ubicación al principio para obtener el orden correcto.
        LinkedList<String> camino = new LinkedList<>();
        for (String nodo = d; nodo != null; nodo = padre.get(nodo)) {
            camino.addFirst(nodo);
        }

        // Crea y devuelve un objeto Ruta con la secuencia de ubicaciones y la distancia total calculada por el algoritmo.
        return new Ruta(new ArrayList<>(camino), distancia.get(d));
    }

    // Devuelve todas las conexiones registradas sin repetirlas.
    // Como el grafo es no dirigido, cada calle está almacenada en ambos sentidos;
    // por eso solo se agrega cuando el ID de origen es menor que el del vecino.
    public List<String> consultarConexiones() {
        List<String> lista = new ArrayList<>();

        // Recorre las ubicaciones en el orden en que fueron registradas.
        for (String origen : ubicaciones.keySet()) {
            for (Map.Entry<String, Double> vecino : conexiones.get(origen).entrySet()) {
                String destino = vecino.getKey();

                // Evita mostrar dos veces la misma conexión.
                if (origen.compareTo(destino) < 0) {
                    String nombreOrigen = ubicaciones.get(origen);
                    String nombreDestino = ubicaciones.get(destino);
                    double distancia = vecino.getValue();

                    lista.add(origen + " (" + nombreOrigen + ") <-> "
                            + destino + " (" + nombreDestino + "): "
                            + distancia + " km");
                }
            }
        }

        return lista;
    }
}
