import java.util.ArrayList;
import java.util.List;

 // Resultado del cálculo de la ruta más corta.
 // Guarda los IDs de las ubicaciones recorridas (en orden) y la distancia total.
 
public class Ruta {
    private final List<String> ubicaciones;
    private final double distanciaTotal;

    public Ruta(List<String> ubicaciones, double distanciaTotal) {
        this.ubicaciones = new ArrayList<>(ubicaciones);
        this.distanciaTotal = distanciaTotal;
    }

    // Devuelve una copia para proteger la lista original.
    public List<String> getUbicaciones() {
        return new ArrayList<>(ubicaciones);
    }

    public double getDistanciaTotal() {
        return distanciaTotal;
    }
}
