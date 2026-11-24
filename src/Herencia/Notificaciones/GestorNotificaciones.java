package notificaciones;

import java.util.ArrayList;

public class GestorNotificaciones {

    // ATRIBUTOS
    // La lista es de tipo Notificacion, por eso acepta cualquier hija
    private ArrayList<Notificacion> notificaciones;

    // CONSTRUCTOR
    public GestorNotificaciones() {
        notificaciones = new ArrayList<>();
    }

    // SET Y GET
    public int getCantidadNotificaciones() {
        return notificaciones.size();
    }

    // MÉTODO TODO PÚBLICO
    // Mete en la lista una notificación que ya fue creada afuera, de cualquier tipo
    public void agregarNotificacion(Notificacion notificacion) {
        if (notificacion != null) {
            notificaciones.add(notificacion);
        }
    }

    // Arma un texto con el mensaje de cada notificación; cada una responde según su tipo real
    public String mostrarNotificaciones() {
        if (notificaciones.isEmpty()) {
            return "No hay notificaciones";
        }
        String texto = "";
        for (Notificacion n : notificaciones) {
            texto += n.generarMensaje() + "\n";
        }
        return texto;
    }
}
