 // Resultado de solicitar un viaje.
 // Si fue exitoso contiene el Viaje creado; si no, contiene el motivo del fallo.
 // Así GestionViajes solo devuelve datos y Main decide qué imprimir.

public class ResultadoSolicitud {
    private final Viaje viaje;
    private final String mensaje;

    public ResultadoSolicitud(Viaje viaje, String mensaje) {
        this.viaje = viaje;
        this.mensaje = mensaje;
    }

    // La solicitud fue exitosa cuando se logró crear el viaje.
    public boolean isExitoso() {
        return viaje != null;
    }

    public Viaje getViaje() {
        return viaje;
    }

    public String getMensaje() {
        return mensaje;
    }
}
