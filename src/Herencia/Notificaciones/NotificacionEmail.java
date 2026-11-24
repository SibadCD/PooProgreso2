package notificaciones;

public class NotificacionEmail extends Notificacion {

    // ATRIBUTOS
    private String asunto;

    // CONSTRUCTOR
    public NotificacionEmail(String destinatario, String mensaje, String asunto) {
        super(destinatario, mensaje);
        setAsunto(asunto);
    }

    // SET Y GET
    public void setAsunto(String asunto) {
        // Si el asunto viene vacío se deja uno por defecto
        if (asunto == null || asunto.trim().isEmpty()) {
            this.asunto = "Sin asunto";
        } else {
            this.asunto = asunto;
        }
    }

    public String getAsunto() {
        return asunto;
    }

    // MÉTODO TODO PÚBLICO
    @Override
    public String generarMensaje() {
        return "[EMAIL] Para: " + getDestinatario() + " | Asunto: " + asunto + " | " + getMensaje();
    }
}
